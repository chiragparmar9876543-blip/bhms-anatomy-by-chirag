package com.example.data.model

import androidx.annotation.DrawableRes

enum class AnatomyPaper(val label: String) {
    PAPER_I("Paper I"),
    PAPER_II("Paper II")
}

enum class AnatomyRegion(
    val id: String,
    val title: String,
    val shortTitle: String,
    val paper: AnatomyPaper,
    val subtitle: String,
    val accentIndex: Int
) {
    GENERAL(
        id = "general",
        title = "General Anatomy & Osteology",
        shortTitle = "General",
        paper = AnatomyPaper.PAPER_I,
        subtitle = "Planes, bones, joints & tissues",
        accentIndex = 0
    ),
    UPPER_LIMB(
        id = "upper_limb",
        title = "Upper Limb",
        shortTitle = "Upper Limb",
        paper = AnatomyPaper.PAPER_I,
        subtitle = "Brachial plexus, axilla & nerves",
        accentIndex = 1
    ),
    LOWER_LIMB(
        id = "lower_limb",
        title = "Lower Limb",
        shortTitle = "Lower Limb",
        paper = AnatomyPaper.PAPER_I,
        subtitle = "Femoral triangle, knee & sciatic nerve",
        accentIndex = 2
    ),
    THORAX(
        id = "thorax",
        title = "Thorax",
        shortTitle = "Thorax",
        paper = AnatomyPaper.PAPER_II,
        subtitle = "Heart, lungs, pleura & diaphragm",
        accentIndex = 3
    ),
    ABDOMEN(
        id = "abdomen",
        title = "Abdomen & Pelvis",
        shortTitle = "Abdomen",
        paper = AnatomyPaper.PAPER_II,
        subtitle = "Inguinal canal, liver, stomach & kidney",
        accentIndex = 4
    ),
    HEAD_NECK(
        id = "head_neck",
        title = "Head, Neck & Neuroanatomy",
        shortTitle = "Head & Neck",
        paper = AnatomyPaper.PAPER_II,
        subtitle = "Brain, cranial nerves & neck triangles",
        accentIndex = 5
    )
}

enum class ExamTag(val label: String) {
    LONG_Q("Long Q"),
    HIGH_YIELD("High-Yield"),
    VIVA("Viva Fav"),
    SHORT_NOTE("Short Note")
}

data class AnatomyNote(
    val id: String,
    val region: AnatomyRegion,
    val title: String,
    val summary: String,
    val examTag: ExamTag,
    val keyPoints: List<String>,
    val clinicalPearl: String,
    val mnemonicTitle: String? = null,
    val mnemonicText: String? = null,
    val linkedDiagramId: String? = null,
    val vivaQuestions: List<String> = emptyList()
)

data class DiagramHotspot(
    val number: Int,
    val label: String,
    val xFraction: Float,
    val yFraction: Float,
    val category: String,
    val description: String,
    val examTip: String
)

enum class SchematicType {
    NONE,
    BRACHIAL_PLEXUS_FLOW,
    ABDOMEN_NINE_REGIONS,
    LONG_BONE_STRUCTURE,
    DIAPHRAGM_OPENINGS
}

data class AnatomyDiagram(
    val id: String,
    val region: AnatomyRegion,
    val title: String,
    val plateNumber: String,
    val subtitle: String,
    @DrawableRes val imageRes: Int? = null,
    val schematicType: SchematicType = SchematicType.NONE,
    val hotspots: List<DiagramHotspot> = emptyList(),
    val legendNote: String,
    val linkedNoteId: String? = null
)

data class McqQuestion(
    val id: String,
    val region: AnatomyRegion,
    val prompt: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String,
    val difficulty: String
)

data class RegionProgress(
    val region: AnatomyRegion,
    val totalNotes: Int,
    val revisedNotes: Int,
    val diagramCount: Int,
    val mcqCount: Int,
    val missedMcqCount: Int
) {
    val noteProgressFraction: Float
        get() = if (totalNotes == 0) 0f else revisedNotes.toFloat() / totalNotes.toFloat()
}
