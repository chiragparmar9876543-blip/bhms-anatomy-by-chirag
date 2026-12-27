package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTransformGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.ArrowBack
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.RestartAlt
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.data.model.AnatomyDiagram
import com.example.data.model.AnatomyRegion
import com.example.data.model.SchematicType
import com.example.ui.AnatomyUiState
import com.example.ui.components.CopyrightCornerBadge
import com.example.ui.components.PlateWatermark
import com.example.ui.components.SchematicDiagramView
import com.example.ui.components.TopScreenHeaderWithCopyright
import kotlin.math.roundToInt

@Composable
fun DiagramsGalleryScreen(
    state: AnatomyUiState,
    onRegionFilterChange: (AnatomyRegion?) -> Unit,
    onOpenDiagram: (String) -> Unit,
    onCopyrightClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val filtered = remember(state.allDiagrams, state.diagramsRegionFilter) {
        if (state.diagramsRegionFilter == null) state.allDiagrams
        else state.allDiagrams.filter { it.region == state.diagramsRegionFilter }
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            TopScreenHeaderWithCopyright(
                eyebrow = "Plates & Schematics",
                title = "Anatomy Diagrams",
                onCopyrightClick = onCopyrightClick
            )
        }

        item {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                item {
                    FilterChip(
                        selected = state.diagramsRegionFilter == null,
                        onClick = { onRegionFilterChange(null) },
                        label = { Text("All (${state.allDiagrams.size})") }
                    )
                }
                items(AnatomyRegion.entries) { region ->
                    val count = state.allDiagrams.count { it.region == region }
                    if (count > 0) {
                        FilterChip(
                            selected = state.diagramsRegionFilter == region,
                            onClick = {
                                onRegionFilterChange(if (state.diagramsRegionFilter == region) null else region)
                            },
                            label = { Text("${region.shortTitle} ($count)") }
                        )
                    }
                }
            }
        }

        items(filtered, key = { it.id }) { diagram ->
            DiagramGalleryCard(
                diagram = diagram,
                onClick = { onOpenDiagram(diagram.id) }
            )
        }
    }
}

@Composable
private fun DiagramGalleryCard(
    diagram: AnatomyDiagram,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("diagram_card_${diagram.id}")
    ) {
        Column {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(4f / 3f)
                    .background(Color(0xFFF8F9F7))
            ) {
                if (diagram.imageRes != null) {
                    val previewPainter = if (LocalInspectionMode.current) painterResource(diagram.imageRes) else null
                    AsyncImage(
                        model = diagram.imageRes,
                        contentDescription = diagram.title,
                        placeholder = previewPainter,
                        error = previewPainter,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    SchematicDiagramView(
                        schematicType = diagram.schematicType,
                        compact = false,
                        modifier = Modifier.fillMaxSize()
                    )
                }

                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = Color(0xD90F4C5C),
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(10.dp)
                ) {
                    Text(
                        text = diagram.plateNumber,
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = Color.White,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }

                PlateWatermark(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(8.dp)
                )
            }

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = diagram.title,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Text(
                        text = diagram.subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.primaryContainer
                ) {
                    Text(
                        text = if (diagram.hotspots.isNotEmpty()) "${diagram.hotspots.size} Pins" else "Schematic",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 5.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun DiagramViewerScreen(
    diagram: AnatomyDiagram,
    selectedHotspotNumber: Int?,
    showHotspots: Boolean,
    onBack: () -> Unit,
    onSelectHotspot: (Int?) -> Unit,
    onToggleHotspots: () -> Unit,
    onOpenLinkedNote: (String) -> Unit,
    onCopyrightClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler(onBack = onBack)

    var scale by remember(diagram.id) { mutableFloatStateOf(1f) }
    var offset by remember(diagram.id) { mutableStateOf(Offset.Zero) }
    val selectedHotspot = diagram.hotspots.find { it.number == selectedHotspotNumber }

    Column(modifier = modifier.fillMaxSize()) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.testTag("diagram_viewer_back_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.ArrowBack,
                        contentDescription = "Back to diagrams"
                    )
                }
                if (diagram.hotspots.isNotEmpty()) {
                    IconButton(
                        onClick = onToggleHotspots,
                        modifier = Modifier.testTag("toggle_hotspots_button")
                    ) {
                        Icon(
                            imageVector = if (showHotspots) Icons.Outlined.Visibility else Icons.Outlined.VisibilityOff,
                            contentDescription = if (showHotspots) "Hide pins for self-test" else "Show pins",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
                if (scale > 1.05f) {
                    IconButton(
                        onClick = {
                            scale = 1f
                            offset = Offset.Zero
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.RestartAlt,
                            contentDescription = "Reset zoom"
                        )
                    }
                }
            }
            CopyrightCornerBadge(onClick = onCopyrightClick)
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    Text(
                        text = "${diagram.plateNumber} · ${diagram.region.title}",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = diagram.title,
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = diagram.subtitle,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            item {
                Card(
                    shape = RoundedCornerShape(20.dp),
                    border = BorderStroke(1.2.dp, MaterialTheme.colorScheme.outlineVariant),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFFF8F9F7)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    BoxWithConstraints(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(4f / 3f)
                            .clip(RoundedCornerShape(20.dp))
                            .pointerInput(diagram.id) {
                                detectTransformGestures { _, pan, zoom, _ ->
                                    val nextScale = (scale * zoom).coerceIn(1f, 3.2f)
                                    val maxX = (size.width * (nextScale - 1f)) / 2f
                                    val maxY = (size.height * (nextScale - 1f)) / 2f
                                    val newOffset = if (nextScale == 1f) {
                                        Offset.Zero
                                    } else {
                                        Offset(
                                            x = (offset.x + pan.x).coerceIn(-maxX, maxX),
                                            y = (offset.y + pan.y).coerceIn(-maxY, maxY)
                                        )
                                    }
                                    scale = nextScale
                                    offset = newOffset
                                }
                            }
                    ) {
                        val boxW = constraints.maxWidth.toFloat()
                        val boxH = constraints.maxHeight.toFloat()

                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .graphicsLayer(
                                    scaleX = scale,
                                    scaleY = scale,
                                    translationX = offset.x,
                                    translationY = offset.y
                                )
                        ) {
                            if (diagram.imageRes != null) {
                                val previewPainter = if (LocalInspectionMode.current) painterResource(diagram.imageRes) else null
                                AsyncImage(
                                    model = diagram.imageRes,
                                    contentDescription = diagram.title,
                                    placeholder = previewPainter,
                                    error = previewPainter,
                                    contentScale = ContentScale.Fit,
                                    modifier = Modifier.fillMaxSize()
                                )
                            } else if (diagram.schematicType != SchematicType.NONE) {
                                SchematicDiagramView(
                                    schematicType = diagram.schematicType,
                                    compact = false,
                                    modifier = Modifier.fillMaxSize()
                                )
                            }

                            if (showHotspots && diagram.hotspots.isNotEmpty()) {
                                diagram.hotspots.forEach { spot ->
                                    val isSelected = spot.number == selectedHotspotNumber
                                    Box(
                                        contentAlignment = Alignment.Center,
                                        modifier = Modifier
                                            .offset {
                                                IntOffset(
                                                    x = (spot.xFraction * boxW).roundToInt() - 24.dp.roundToPx(),
                                                    y = (spot.yFraction * boxH).roundToInt() - 24.dp.roundToPx()
                                                )
                                            }
                                            .minimumInteractiveComponentSize()
                                            .size(48.dp)
                                            .clickable { onSelectHotspot(spot.number) }
                                            .testTag("hotspot_pin_${spot.number}")
                                    ) {
                                        Box(
                                            contentAlignment = Alignment.Center,
                                            modifier = Modifier
                                                .size(if (isSelected) 28.dp else 22.dp)
                                                .clip(CircleShape)
                                                .background(
                                                    if (isSelected) Color(0xFF9E2A2B)
                                                    else Color(0xE60F4C5C)
                                                )
                                                .border(
                                                    width = if (isSelected) 2.5.dp else 1.5.dp,
                                                    color = Color.White,
                                                    shape = CircleShape
                                                )
                                        ) {
                                            Text(
                                                text = "${spot.number}",
                                                style = MaterialTheme.typography.labelSmall.copy(
                                                    fontWeight = FontWeight.Bold
                                                ),
                                                color = Color.White
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        PlateWatermark(
                            modifier = Modifier
                                .align(Alignment.BottomEnd)
                                .padding(10.dp)
                        )
                    }
                }
            }

            if (diagram.hotspots.isNotEmpty()) {
                item {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        items(diagram.hotspots, key = { it.number }) { spot ->
                            FilterChip(
                                selected = spot.number == selectedHotspotNumber,
                                onClick = { onSelectHotspot(spot.number) },
                                label = { Text("${spot.number}. ${spot.label}") }
                            )
                        }
                    }
                }

                item {
                    AnimatedVisibility(visible = selectedHotspot != null) {
                        selectedHotspot?.let { spot ->
                            Card(
                                shape = RoundedCornerShape(18.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                border = BorderStroke(1.2.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(16.dp),
                                    verticalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Box(
                                            contentAlignment = Alignment.Center,
                                            modifier = Modifier
                                                .size(26.dp)
                                                .clip(CircleShape)
                                                .background(MaterialTheme.colorScheme.secondary)
                                        ) {
                                            Text(
                                                text = "${spot.number}",
                                                style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                                                color = Color.White
                                            )
                                        }
                                        Text(
                                            text = spot.label,
                                            style = MaterialTheme.typography.titleLarge,
                                            modifier = Modifier.weight(1f)
                                        )
                                        Surface(
                                            shape = RoundedCornerShape(8.dp),
                                            color = MaterialTheme.colorScheme.primaryContainer
                                        ) {
                                            Text(
                                                text = spot.category,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.onPrimaryContainer,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                            )
                                        }
                                    }
                                    Text(
                                        text = spot.description,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface
                                    )
                                    Surface(
                                        shape = RoundedCornerShape(10.dp),
                                        color = MaterialTheme.colorScheme.tertiaryContainer,
                                        modifier = Modifier.fillMaxWidth()
                                    ) {
                                        Text(
                                            text = "Exam Tip: ${spot.examTip}",
                                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                                            color = MaterialTheme.colorScheme.onTertiaryContainer,
                                            modifier = Modifier.padding(10.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            item {
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = diagram.legendNote,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(14.dp)
                    )
                }
            }

            if (diagram.linkedNoteId != null) {
                item {
                    OutlinedButton(
                        onClick = { onOpenLinkedNote(diagram.linkedNoteId) },
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                            .testTag("diagram_open_note_button")
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.MenuBook,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Read Companion Notes")
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(6.dp))
            }
        }
    }
}
