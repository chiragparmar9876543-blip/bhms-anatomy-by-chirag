package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccessibilityNew
import androidx.compose.material.icons.outlined.Biotech
import androidx.compose.material.icons.outlined.Copyright
import androidx.compose.material.icons.outlined.DirectionsRun
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.PanTool
import androidx.compose.material.icons.outlined.Psychology
import androidx.compose.material.icons.outlined.Restaurant
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.model.AnatomyRegion
import com.example.data.model.ExamTag

/**
 * Corner copyright pill required across screens attributing Chirag Parmar.
 * Keeps a generous 48.dp interactive touch target without visually crowding the header.
 */
@Composable
fun CopyrightCornerBadge(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    darkBackdrop: Boolean = false
) {
    val bgColor = if (darkBackdrop) {
        Color.Black.copy(alpha = 0.28f)
    } else {
        MaterialTheme.colorScheme.surfaceContainerHigh.copy(alpha = 0.85f)
    }
    val fgColor = if (darkBackdrop) {
        Color(0xFFF4F7F6)
    } else {
        MaterialTheme.colorScheme.onSurfaceVariant
    }
    val borderColor = if (darkBackdrop) {
        Color.White.copy(alpha = 0.24f)
    } else {
        MaterialTheme.colorScheme.outlineVariant
    }

    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(999.dp),
        color = bgColor,
        border = BorderStroke(0.8.dp, borderColor),
        modifier = modifier
            .minimumInteractiveComponentSize()
            .testTag("copyright_corner_badge")
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
        ) {
            Icon(
                imageVector = Icons.Outlined.Copyright,
                contentDescription = "Copyright Chirag Parmar",
                tint = fgColor,
                modifier = Modifier.size(12.dp)
            )
            Text(
                text = "Chirag Parmar",
                style = MaterialTheme.typography.labelSmall.copy(
                    fontWeight = FontWeight.SemiBold,
                    letterSpacing = 0.2.sp
                ),
                color = fgColor,
                maxLines = 1
            )
        }
    }
}

/**
 * Subtle signed corner mark stamped onto anatomical plates and schematics.
 */
@Composable
fun PlateWatermark(modifier: Modifier = Modifier) {
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = Color(0xCCFFFFFF),
        border = BorderStroke(0.6.dp, Color(0x440F4C5C)),
        modifier = modifier
    ) {
        Text(
            text = stringResource(R.string.copyright_label),
            style = MaterialTheme.typography.labelSmall.copy(
                fontWeight = FontWeight.SemiBold,
                letterSpacing = 0.25.sp
            ),
            color = Color(0xFF0F4C5C),
            modifier = Modifier.padding(horizontal = 7.dp, vertical = 3.dp)
        )
    }
}

@Composable
fun AboutCopyrightDialog(onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        icon = {
            Icon(
                imageVector = Icons.Outlined.Copyright,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )
        },
        title = {
            Text(
                text = stringResource(R.string.about_title),
                style = MaterialTheme.typography.headlineSmall
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = stringResource(R.string.about_body),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                Text(
                    text = "Author & Copyright",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = stringResource(R.string.copyright_full),
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "All syllabus notes, schematics, and practice items are compiled strictly for educational reference. Progress is saved offline on this device.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = onDismiss,
                modifier = Modifier.testTag("about_dialog_close_button")
            ) {
                Text("Close")
            }
        }
    )
}

@Composable
fun ExamTagBadge(tag: ExamTag, modifier: Modifier = Modifier) {
    val (bg, fg) = when (tag) {
        ExamTag.LONG_Q -> MaterialTheme.colorScheme.secondaryContainer to MaterialTheme.colorScheme.onSecondaryContainer
        ExamTag.HIGH_YIELD -> MaterialTheme.colorScheme.primaryContainer to MaterialTheme.colorScheme.onPrimaryContainer
        ExamTag.VIVA -> MaterialTheme.colorScheme.tertiaryContainer to MaterialTheme.colorScheme.onTertiaryContainer
        ExamTag.SHORT_NOTE -> MaterialTheme.colorScheme.surfaceContainerHigh to MaterialTheme.colorScheme.onSurfaceVariant
    }
    Surface(
        shape = RoundedCornerShape(8.dp),
        color = bg,
        modifier = modifier
    ) {
        Text(
            text = tag.label,
            style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.SemiBold),
            color = fg,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
        )
    }
}

fun regionIcon(region: AnatomyRegion): ImageVector = when (region) {
    AnatomyRegion.GENERAL -> Icons.Outlined.AccessibilityNew
    AnatomyRegion.UPPER_LIMB -> Icons.Outlined.PanTool
    AnatomyRegion.LOWER_LIMB -> Icons.Outlined.DirectionsRun
    AnatomyRegion.THORAX -> Icons.Outlined.FavoriteBorder
    AnatomyRegion.ABDOMEN -> Icons.Outlined.Restaurant
    AnatomyRegion.HEAD_NECK -> Icons.Outlined.Psychology
}

@Composable
fun regionAccentColor(region: AnatomyRegion): Color = when (region) {
    AnatomyRegion.GENERAL -> MaterialTheme.colorScheme.primary
    AnatomyRegion.UPPER_LIMB -> MaterialTheme.colorScheme.tertiary
    AnatomyRegion.LOWER_LIMB -> MaterialTheme.colorScheme.primary
    AnatomyRegion.THORAX -> MaterialTheme.colorScheme.secondary
    AnatomyRegion.ABDOMEN -> MaterialTheme.colorScheme.tertiary
    AnatomyRegion.HEAD_NECK -> MaterialTheme.colorScheme.secondary
}

@Composable
fun regionAccentContainer(region: AnatomyRegion): Color = when (region) {
    AnatomyRegion.GENERAL -> MaterialTheme.colorScheme.primaryContainer
    AnatomyRegion.UPPER_LIMB -> MaterialTheme.colorScheme.tertiaryContainer
    AnatomyRegion.LOWER_LIMB -> MaterialTheme.colorScheme.primaryContainer
    AnatomyRegion.THORAX -> MaterialTheme.colorScheme.secondaryContainer
    AnatomyRegion.ABDOMEN -> MaterialTheme.colorScheme.tertiaryContainer
    AnatomyRegion.HEAD_NECK -> MaterialTheme.colorScheme.secondaryContainer
}

@Composable
fun TopScreenHeaderWithCopyright(
    eyebrow: String,
    title: String,
    onCopyrightClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Column(modifier = Modifier.weight(1f).padding(end = 8.dp)) {
                Text(
                    text = eyebrow.uppercase(),
                    style = MaterialTheme.typography.labelSmall.copy(
                        letterSpacing = 1.2.sp,
                        fontWeight = FontWeight.SemiBold
                    ),
                    color = MaterialTheme.colorScheme.primary
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
            CopyrightCornerBadge(onClick = onCopyrightClick)
        }
    }
}
