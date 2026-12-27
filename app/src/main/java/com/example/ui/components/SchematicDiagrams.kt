package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.SchematicType

@Composable
fun SchematicDiagramView(
    schematicType: SchematicType,
    modifier: Modifier = Modifier,
    compact: Boolean = false
) {
    Box(
        modifier = modifier
            .background(Color(0xFFF8F9F7))
            .padding(if (compact) 8.dp else 12.dp)
    ) {
        when (schematicType) {
            SchematicType.BRACHIAL_PLEXUS_FLOW -> BrachialPlexusFlowSchematic(compact = compact)
            SchematicType.ABDOMEN_NINE_REGIONS -> AbdomenNineRegionsSchematic(compact = compact)
            SchematicType.LONG_BONE_STRUCTURE -> LongBoneStructureSchematic(compact = compact)
            SchematicType.DIAPHRAGM_OPENINGS -> DiaphragmOpeningsSchematic(compact = compact)
            SchematicType.NONE -> Unit
        }
    }
}

@Composable
private fun BrachialPlexusFlowSchematic(compact: Boolean) {
    val measurer = rememberTextMeasurer()
    val nerveColor = Color(0xFFB07D2B)
    val tealColor = Color(0xFF0F4C5C)
    val crimsonColor = Color(0xFF9E2A2B)
    val inkColor = Color(0xFF1F2D31)

    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val colX = listOf(w * 0.08f, w * 0.28f, w * 0.48f, w * 0.68f, w * 0.87f)
        val headers = listOf("ROOTS", "TRUNKS", "DIV.", "CORDS", "BRANCH")

        if (!compact) {
            headers.forEachIndexed { i, title ->
                val res = measurer.measure(
                    title,
                    TextStyle(fontSize = 9.sp, fontWeight = FontWeight.Bold, color = tealColor, letterSpacing = 0.6.sp)
                )
                drawText(res, topLeft = Offset(colX[i] - res.size.width / 2f, h * 0.04f))
            }
        }

        val rY = listOf(h * 0.22f, h * 0.36f, h * 0.50f, h * 0.64f, h * 0.78f)
        val tY = listOf(h * 0.29f, h * 0.50f, h * 0.71f)
        val cY = listOf(h * 0.27f, h * 0.50f, h * 0.73f)
        val bY = listOf(h * 0.21f, h * 0.34f, h * 0.47f, h * 0.60f, h * 0.76f)
        val strokeW = if (compact) 2.2f else 3.4f

        // Roots -> Trunks
        drawLine(nerveColor, Offset(colX[0], rY[0]), Offset(colX[1], tY[0]), strokeW, StrokeCap.Round)
        drawLine(nerveColor, Offset(colX[0], rY[1]), Offset(colX[1], tY[0]), strokeW, StrokeCap.Round)
        drawLine(nerveColor, Offset(colX[0], rY[2]), Offset(colX[1], tY[1]), strokeW, StrokeCap.Round)
        drawLine(nerveColor, Offset(colX[0], rY[3]), Offset(colX[1], tY[2]), strokeW, StrokeCap.Round)
        drawLine(nerveColor, Offset(colX[0], rY[4]), Offset(colX[1], tY[2]), strokeW, StrokeCap.Round)

        // Posterior divisions (dashed-look muted teal) -> Posterior cord (middle)
        val postW = if (compact) 1.8f else 2.6f
        tY.forEach { ty ->
            drawLine(tealColor.copy(alpha = 0.7f), Offset(colX[1], ty), Offset(colX[2], (ty + cY[1]) / 2f), postW, StrokeCap.Round)
            drawLine(tealColor.copy(alpha = 0.7f), Offset(colX[2], (ty + cY[1]) / 2f), Offset(colX[3], cY[1]), postW, StrokeCap.Round)
        }

        // Anterior divisions -> Lateral & Medial cords
        drawLine(nerveColor, Offset(colX[1], tY[0]), Offset(colX[3], cY[0]), strokeW, StrokeCap.Round)
        drawLine(nerveColor, Offset(colX[1], tY[1]), Offset(colX[3], cY[0]), strokeW, StrokeCap.Round)
        drawLine(nerveColor, Offset(colX[1], tY[2]), Offset(colX[3], cY[2]), strokeW, StrokeCap.Round)

        // Cords -> Branches
        drawLine(nerveColor, Offset(colX[3], cY[0]), Offset(colX[4], bY[0]), strokeW, StrokeCap.Round)
        drawLine(crimsonColor, Offset(colX[3], cY[0]), Offset(colX[4], bY[1]), strokeW, StrokeCap.Round)
        drawLine(crimsonColor, Offset(colX[3], cY[2]), Offset(colX[4], bY[1]), strokeW, StrokeCap.Round)
        drawLine(tealColor, Offset(colX[3], cY[1]), Offset(colX[4], bY[2]), strokeW, StrokeCap.Round)
        drawLine(tealColor, Offset(colX[3], cY[1]), Offset(colX[4], bY[3]), strokeW, StrokeCap.Round)
        drawLine(nerveColor, Offset(colX[3], cY[2]), Offset(colX[4], bY[4]), strokeW, StrokeCap.Round)

        val rootLabels = listOf("C5", "C6", "C7", "C8", "T1")
        rY.forEachIndexed { idx, y ->
            drawCircle(Color.White, if (compact) 4f else 11f, Offset(colX[0], y))
            drawCircle(nerveColor, if (compact) 4f else 11f, Offset(colX[0], y), style = Stroke(2f))
            if (!compact) {
                val res = measurer.measure(rootLabels[idx], TextStyle(fontSize = 9.sp, fontWeight = FontWeight.Bold, color = inkColor))
                drawText(res, topLeft = Offset(colX[0] - res.size.width / 2f, y - res.size.height / 2f))
            }
        }

        val trunkLabels = listOf("Upper", "Mid", "Lower")
        tY.forEachIndexed { idx, y ->
            val bw = if (compact) 16f else 44f
            val bh = if (compact) 9f else 20f
            drawRoundRect(Color(0xFFF9EBD2), Offset(colX[1] - bw / 2f, y - bh / 2f), Size(bw, bh), CornerRadius(6f, 6f))
            drawRoundRect(nerveColor, Offset(colX[1] - bw / 2f, y - bh / 2f), Size(bw, bh), CornerRadius(6f, 6f), style = Stroke(1.5f))
            if (!compact) {
                val res = measurer.measure(trunkLabels[idx], TextStyle(fontSize = 8.5.sp, fontWeight = FontWeight.SemiBold, color = inkColor))
                drawText(res, topLeft = Offset(colX[1] - res.size.width / 2f, y - res.size.height / 2f))
            }
        }

        val cordLabels = listOf("Lat", "Post", "Med")
        cY.forEachIndexed { idx, y ->
            val bw = if (compact) 16f else 40f
            val bh = if (compact) 9f else 20f
            val bg = if (idx == 1) Color(0xFFCBE8EE) else Color(0xFFFADBD8)
            val border = if (idx == 1) tealColor else crimsonColor
            drawRoundRect(bg, Offset(colX[3] - bw / 2f, y - bh / 2f), Size(bw, bh), CornerRadius(6f, 6f))
            drawRoundRect(border, Offset(colX[3] - bw / 2f, y - bh / 2f), Size(bw, bh), CornerRadius(6f, 6f), style = Stroke(1.5f))
            if (!compact) {
                val res = measurer.measure(cordLabels[idx], TextStyle(fontSize = 8.5.sp, fontWeight = FontWeight.SemiBold, color = inkColor))
                drawText(res, topLeft = Offset(colX[3] - res.size.width / 2f, y - res.size.height / 2f))
            }
        }

        val branchLabels = listOf("Musc.", "Median", "Axillary", "Radial", "Ulnar")
        bY.forEachIndexed { idx, y ->
            drawCircle(tealColor, if (compact) 3.5f else 5f, Offset(colX[4], y))
            if (!compact) {
                val res = measurer.measure(branchLabels[idx], TextStyle(fontSize = 9.sp, fontWeight = FontWeight.SemiBold, color = inkColor))
                drawText(res, topLeft = Offset(colX[4] - res.size.width / 2f, y + 7f))
            }
        }

        if (!compact) {
            val leg = measurer.measure(
                "Gold: Anterior divisions   •   Teal: Posterior divisions   •   Red: Median 'M' union",
                TextStyle(fontSize = 8.5.sp, color = Color(0xFF445458), fontWeight = FontWeight.Medium)
            )
            drawText(leg, topLeft = Offset((w - leg.size.width) / 2f, h * 0.90f))
        }
    }
}

@Composable
private fun AbdomenNineRegionsSchematic(compact: Boolean) {
    val cells = listOf(
        listOf("R. Hypochondriac" to "Liver, GB", "Epigastric" to "Stomach, Pancreas", "L. Hypochondriac" to "Spleen, Fundus"),
        listOf("R. Lumbar" to "Asc. Colon, R. Kidney", "Umbilical" to "Small Intestine", "L. Lumbar" to "Desc. Colon, L. Kidney"),
        listOf("R. Iliac" to "Caecum, Appendix", "Hypogastric" to "Bladder, Uterus", "L. Iliac" to "Sigmoid Colon")
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(if (compact) 2.dp else 8.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (!compact) {
            Text(
                text = "Midclavicular Lines (Vertical)  •  Subcostal (L1–3) & Transtubercular (L5)",
                style = MaterialTheme.typography.labelSmall,
                color = Color(0xFF0F4C5C),
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(bottom = 8.dp)
            )
        }
        Surface(
            shape = RoundedCornerShape(14.dp),
            color = Color.White,
            border = BorderStroke(1.5.dp, Color(0xFF0F4C5C)),
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            Column(modifier = Modifier.fillMaxSize()) {
                cells.forEachIndexed { rIdx, rowItems ->
                    Row(modifier = Modifier.weight(1f).fillMaxWidth()) {
                        rowItems.forEachIndexed { cIdx, (title, organs) ->
                            val bgTint = if ((rIdx + cIdx) % 2 == 0) Color(0xFFF3F8F7) else Color(0xFFFFFFFF)
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier
                                    .weight(1f)
                                    .fillMaxHeight()
                                    .background(bgTint)
                                    .padding(if (compact) 2.dp else 6.dp)
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text(
                                        text = if (compact) title.take(5) else title,
                                        style = if (compact) MaterialTheme.typography.labelSmall.copy(fontSize = 8.sp)
                                        else MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                        color = Color(0xFF0F4C5C),
                                        textAlign = TextAlign.Center,
                                        maxLines = 2
                                    )
                                    if (!compact) {
                                        Text(
                                            text = organs,
                                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.5.sp),
                                            color = Color(0xFF55656A),
                                            textAlign = TextAlign.Center,
                                            maxLines = 2,
                                            modifier = Modifier.padding(top = 2.dp)
                                        )
                                    }
                                }
                            }
                            if (cIdx < 2) {
                                VerticalDivider(thickness = 1.dp, color = Color(0xFF9E2A2B).copy(alpha = 0.6f))
                            }
                        }
                    }
                    if (rIdx < 2) {
                        HorizontalDivider(thickness = 1.dp, color = Color(0xFF0F4C5C).copy(alpha = 0.55f))
                    }
                }
            }
        }
    }
}

@Composable
private fun LongBoneStructureSchematic(compact: Boolean) {
    val measurer = rememberTextMeasurer()
    val boneFill = Color(0xFFEDE6D6)
    val boneStroke = Color(0xFF4A4236)
    val cartilage = Color(0xFF9CCED8)
    val marrow = Color(0xFFD69F4C)
    val artery = Color(0xFF9E2A2B)
    val ink = Color(0xFF1F2D31)

    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val cx = w * (if (compact) 0.5f else 0.34f)
        val shaftW = w * (if (compact) 0.16f else 0.11f)

        // Bone outer silhouette
        val path = Path().apply {
            moveTo(cx - shaftW * 0.6f, h * 0.25f)
            cubicTo(cx - shaftW * 1.4f, h * 0.12f, cx - shaftW * 0.8f, h * 0.08f, cx, h * 0.09f)
            cubicTo(cx + shaftW * 0.8f, h * 0.08f, cx + shaftW * 1.4f, h * 0.12f, cx + shaftW * 0.6f, h * 0.25f)
            lineTo(cx + shaftW * 0.5f, h * 0.74f)
            cubicTo(cx + shaftW * 1.3f, h * 0.88f, cx + shaftW * 0.8f, h * 0.92f, cx, h * 0.91f)
            cubicTo(cx - shaftW * 0.8f, h * 0.92f, cx - shaftW * 1.3f, h * 0.88f, cx - shaftW * 0.5f, h * 0.74f)
            close()
        }
        drawPath(path, color = boneFill)
        drawPath(path, color = boneStroke, style = Stroke(width = if (compact) 2f else 3f))

        // Articular cartilage cap (top)
        drawArc(
            color = cartilage,
            startAngle = 195f,
            sweepAngle = 150f,
            useCenter = false,
            topLeft = Offset(cx - shaftW * 0.95f, h * 0.08f),
            size = Size(shaftW * 1.9f, h * 0.14f),
            style = Stroke(width = if (compact) 4f else 7f, cap = StrokeCap.Round)
        )

        // Epiphyseal plate line (growth plate)
        drawLine(
            color = Color(0xFF0F4C5C),
            start = Offset(cx - shaftW * 0.85f, h * 0.21f),
            end = Offset(cx + shaftW * 0.85f, h * 0.21f),
            strokeWidth = if (compact) 3f else 5f,
            cap = StrokeCap.Round
        )

        // Medullary cavity (yellow marrow)
        drawRoundRect(
            color = marrow.copy(alpha = 0.65f),
            topLeft = Offset(cx - shaftW * 0.26f, h * 0.34f),
            size = Size(shaftW * 0.52f, h * 0.33f),
            cornerRadius = CornerRadius(12f, 12f)
        )

        // Nutrient artery entering shaft obliquely
        drawLine(
            color = artery,
            start = Offset(cx + shaftW * 0.85f, h * 0.50f),
            end = Offset(cx + shaftW * 0.12f, h * 0.44f),
            strokeWidth = if (compact) 2.2f else 3.5f,
            cap = StrokeCap.Round
        )
        drawLine(artery, Offset(cx + shaftW * 0.12f, h * 0.44f), Offset(cx, h * 0.33f), 2.4f, StrokeCap.Round)
        drawLine(artery, Offset(cx + shaftW * 0.12f, h * 0.44f), Offset(cx, h * 0.63f), 2.4f, StrokeCap.Round)

        if (!compact) {
            val labels = listOf(
                Triple(0.11f, "Articular Cartilage", "Hyaline (no periosteum)"),
                Triple(0.17f, "Epiphysis", "Secondary ossification"),
                Triple(0.22f, "Epiphyseal Plate", "Longitudinal growth"),
                Triple(0.29f, "Metaphysis", "Hairpin artery loops"),
                Triple(0.47f, "Nutrient Artery", "Supplies inner 2/3 cortex"),
                Triple(0.60f, "Diaphysis & Marrow", "Compact bone shaft"),
                Triple(0.76f, "Periosteum", "Outer fibrous + osteogenic")
            )
            labels.forEach { (yf, name, sub) ->
                val y = h * yf
                drawLine(
                    color = boneStroke.copy(alpha = 0.45f),
                    start = Offset(cx + shaftW * 0.72f, y),
                    end = Offset(w * 0.53f, y),
                    strokeWidth = 1.5f
                )
                drawCircle(Color(0xFF0F4C5C), 4f, Offset(cx + shaftW * 0.72f, y))
                val t1 = measurer.measure(name, TextStyle(fontSize = 10.5.sp, fontWeight = FontWeight.Bold, color = ink))
                val t2 = measurer.measure(sub, TextStyle(fontSize = 9.sp, color = Color(0xFF55656A)))
                drawText(t1, topLeft = Offset(w * 0.55f, y - t1.size.height * 0.55f))
                drawText(t2, topLeft = Offset(w * 0.55f, y + t1.size.height * 0.35f))
            }
        }
    }
}

@Composable
private fun DiaphragmOpeningsSchematic(compact: Boolean) {
    val measurer = rememberTextMeasurer()
    val muscle = Color(0xFFC98B84)
    val tendon = Color(0xFFF3EFE6)
    val stroke = Color(0xFF6B3530)
    val teal = Color(0xFF0F4C5C)
    val amber = Color(0xFFB07D2B)
    val crimson = Color(0xFF9E2A2B)
    val ink = Color(0xFF1F2D31)

    Canvas(modifier = Modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        val cx = w * 0.5f
        val cy = h * (if (compact) 0.50f else 0.44f)

        // Muscular outer dome silhouette
        drawOval(
            color = muscle.copy(alpha = 0.85f),
            topLeft = Offset(cx - w * 0.42f, cy - h * 0.30f),
            size = Size(w * 0.84f, h * 0.60f)
        )
        drawOval(
            color = stroke,
            topLeft = Offset(cx - w * 0.42f, cy - h * 0.30f),
            size = Size(w * 0.84f, h * 0.60f),
            style = Stroke(width = if (compact) 2f else 3f)
        )

        // Trifoliate central tendon
        drawOval(
            color = tendon,
            topLeft = Offset(cx - w * 0.24f, cy - h * 0.16f),
            size = Size(w * 0.48f, h * 0.28f)
        )
        drawOval(
            color = stroke.copy(alpha = 0.5f),
            topLeft = Offset(cx - w * 0.24f, cy - h * 0.16f),
            size = Size(w * 0.48f, h * 0.28f),
            style = Stroke(width = 1.5f)
        )

        val r = if (compact) 11f else 22f
        val t8 = Offset(cx - w * 0.12f, cy - h * 0.05f)
        val t10 = Offset(cx + w * 0.02f, cy + h * 0.09f)
        val t12 = Offset(cx, cy + h * 0.24f)

        // T8 Caval opening
        drawCircle(teal, r, t8)
        // T10 Oesophageal opening
        drawCircle(amber, r, t10)
        // T12 Aortic hiatus
        drawCircle(crimson, r, t12)

        if (!compact) {
            listOf(Triple(t8, "T8", "IVC"), Triple(t10, "T10", "Oes."), Triple(t12, "T12", "Aorta")).forEach { (pt, lvl, _) ->
                val res = measurer.measure(lvl, TextStyle(fontSize = 10.sp, fontWeight = FontWeight.Bold, color = Color.White))
                drawText(res, topLeft = Offset(pt.x - res.size.width / 2f, pt.y - res.size.height / 2f))
            }
            val legend = listOf(
                Pair(teal, "T8 Caval Opening (Central Tendon): IVC + R. Phrenic n."),
                Pair(amber, "T10 Oesophageal (Right Crus): Oesophagus + Vagus nn."),
                Pair(crimson, "T12 Aortic Hiatus (Median Arcuate): Aorta + Thoracic Duct")
            )
            legend.forEachIndexed { i, (col, text) ->
                val ly = h * (0.77f + i * 0.075f)
                drawCircle(col, 6f, Offset(w * 0.08f, ly + 8f))
                val res = measurer.measure(text, TextStyle(fontSize = 9.5.sp, fontWeight = FontWeight.Medium, color = ink))
                drawText(res, topLeft = Offset(w * 0.12f, ly))
            }
        }
    }
}
