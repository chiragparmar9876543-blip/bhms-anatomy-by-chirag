package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AnatomyRepository
import com.example.data.local.AnatomyDatabase
import com.example.data.local.NoteProgressEntity
import com.example.data.local.QuizAttemptEntity
import com.example.data.model.AnatomyDiagram
import com.example.data.model.AnatomyNote
import com.example.data.model.AnatomyPaper
import com.example.data.model.AnatomyRegion
import com.example.data.model.McqQuestion
import com.example.data.model.RegionProgress
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class MainTab(val route: String, val label: String) {
    ATLAS("atlas", "Atlas"),
    NOTES("notes", "Notes"),
    DIAGRAMS("diagrams", "Diagrams"),
    QUIZ("quiz", "MCQs")
}

data class ActiveQuizState(
    val title: String,
    val questions: List<McqQuestion>,
    val currentIndex: Int = 0,
    val selectedAnswers: Map<String, Int> = emptyMap(),
    val isFinished: Boolean = false
) {
    val currentQuestion: McqQuestion?
        get() = questions.getOrNull(currentIndex)

    val correctCount: Int
        get() = questions.count { q -> selectedAnswers[q.id] == q.correctIndex }

    val missedIds: List<String>
        get() = questions.filter { q ->
            val ans = selectedAnswers[q.id]
            ans != null && ans != q.correctIndex
        }.map { it.id }

    val correctIds: List<String>
        get() = questions.filter { q -> selectedAnswers[q.id] == q.correctIndex }.map { it.id }
}

data class AnatomyUiState(
    val selectedTab: MainTab = MainTab.ATLAS,
    val searchQuery: String = "",
    val notesPaperFilter: AnatomyPaper? = null,
    val notesRegionFilter: AnatomyRegion? = null,
    val notesSavedOnly: Boolean = false,
    val diagramsRegionFilter: AnatomyRegion? = null,
    val quizRegionFilter: AnatomyRegion? = null,
    val quizLength: Int = 10,
    val openNoteId: String? = null,
    val openDiagramId: String? = null,
    val selectedHotspotNumber: Int? = 1,
    val showHotspots: Boolean = true,
    val activeQuiz: ActiveQuizState? = null,
    val showAboutDialog: Boolean = false,
    val noteProgress: Map<String, NoteProgressEntity> = emptyMap(),
    val quizAttempts: List<QuizAttemptEntity> = emptyList(),
    val missedQuestionIds: Set<String> = emptySet(),
    val allNotes: List<AnatomyNote> = emptyList(),
    val allDiagrams: List<AnatomyDiagram> = emptyList(),
    val allQuestions: List<McqQuestion> = emptyList()
) {
    val totalRevisedNotes: Int
        get() = noteProgress.values.count { it.isRevised }

    val totalBookmarkedNotes: Int
        get() = noteProgress.values.count { it.isBookmarked }

    val bestQuizPercent: Int
        get() = quizAttempts.maxOfOrNull { attempt ->
            if (attempt.totalQuestions == 0) 0
            else (attempt.correctAnswers * 100) / attempt.totalQuestions
        } ?: 0

    val overallAccuracyPercent: Int
        get() {
            val totalQ = quizAttempts.sumOf { it.totalQuestions }
            val totalC = quizAttempts.sumOf { it.correctAnswers }
            return if (totalQ == 0) 0 else (totalC * 100) / totalQ
        }

    val openNote: AnatomyNote?
        get() = allNotes.find { it.id == openNoteId }

    val openDiagram: AnatomyDiagram?
        get() = allDiagrams.find { it.id == openDiagramId }

    val regionSummaries: List<RegionProgress>
        get() = AnatomyRegion.entries.map { region ->
            val rNotes = allNotes.filter { it.region == region }
            val rRevised = rNotes.count { noteProgress[it.id]?.isRevised == true }
            val rDiagrams = allDiagrams.count { it.region == region }
            val rMcqs = allQuestions.filter { it.region == region }
            val rMissed = rMcqs.count { missedQuestionIds.contains(it.id) }
            RegionProgress(
                region = region,
                totalNotes = rNotes.size,
                revisedNotes = rRevised,
                diagramCount = rDiagrams,
                mcqCount = rMcqs.size,
                missedMcqCount = rMissed
            )
        }
}

private data class LocalNavState(
    val selectedTab: MainTab = MainTab.ATLAS,
    val searchQuery: String = "",
    val notesPaperFilter: AnatomyPaper? = null,
    val notesRegionFilter: AnatomyRegion? = null,
    val notesSavedOnly: Boolean = false,
    val diagramsRegionFilter: AnatomyRegion? = null,
    val quizRegionFilter: AnatomyRegion? = null,
    val quizLength: Int = 10,
    val openNoteId: String? = null,
    val openDiagramId: String? = null,
    val selectedHotspotNumber: Int? = 1,
    val showHotspots: Boolean = true,
    val activeQuiz: ActiveQuizState? = null,
    val showAboutDialog: Boolean = false
)

class AnatomyViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = AnatomyRepository(AnatomyDatabase.getInstance(application).anatomyDao())

    private val localState = MutableStateFlow(LocalNavState())

    val uiState: StateFlow<AnatomyUiState> = combine(
        localState,
        repository.noteProgressMap,
        repository.quizAttempts,
        repository.missedQuestionIds
    ) { local, progressMap, attempts, missedIds ->
        AnatomyUiState(
            selectedTab = local.selectedTab,
            searchQuery = local.searchQuery,
            notesPaperFilter = local.notesPaperFilter,
            notesRegionFilter = local.notesRegionFilter,
            notesSavedOnly = local.notesSavedOnly,
            diagramsRegionFilter = local.diagramsRegionFilter,
            quizRegionFilter = local.quizRegionFilter,
            quizLength = local.quizLength,
            openNoteId = local.openNoteId,
            openDiagramId = local.openDiagramId,
            selectedHotspotNumber = local.selectedHotspotNumber,
            showHotspots = local.showHotspots,
            activeQuiz = local.activeQuiz,
            showAboutDialog = local.showAboutDialog,
            noteProgress = progressMap,
            quizAttempts = attempts,
            missedQuestionIds = missedIds,
            allNotes = repository.notes,
            allDiagrams = repository.diagrams,
            allQuestions = repository.questions
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = AnatomyUiState(
            allNotes = repository.notes,
            allDiagrams = repository.diagrams,
            allQuestions = repository.questions
        )
    )

    fun selectTab(tab: MainTab) {
        localState.update { it.copy(selectedTab = tab, openNoteId = null, openDiagramId = null) }
    }

    fun updateSearchQuery(query: String) {
        localState.update { it.copy(searchQuery = query) }
    }

    fun openRegionNotes(region: AnatomyRegion) {
        localState.update {
            it.copy(
                selectedTab = MainTab.NOTES,
                notesRegionFilter = region,
                notesPaperFilter = null,
                notesSavedOnly = false,
                openNoteId = null,
                openDiagramId = null
            )
        }
    }

    fun setNotesPaperFilter(paper: AnatomyPaper?) {
        localState.update { it.copy(notesPaperFilter = paper) }
    }

    fun setNotesRegionFilter(region: AnatomyRegion?) {
        localState.update { it.copy(notesRegionFilter = region) }
    }

    fun toggleNotesSavedOnly() {
        localState.update { it.copy(notesSavedOnly = !it.notesSavedOnly) }
    }

    fun setDiagramsRegionFilter(region: AnatomyRegion?) {
        localState.update { it.copy(diagramsRegionFilter = region) }
    }

    fun openNote(noteId: String) {
        localState.update { it.copy(openNoteId = noteId, openDiagramId = null) }
    }

    fun closeNote() {
        localState.update { it.copy(openNoteId = null) }
    }

    fun openDiagram(diagramId: String) {
        val firstHotspot = repository.getDiagramById(diagramId)?.hotspots?.firstOrNull()?.number
        localState.update {
            it.copy(
                openDiagramId = diagramId,
                openNoteId = null,
                selectedHotspotNumber = firstHotspot,
                showHotspots = true
            )
        }
    }

    fun closeDiagram() {
        localState.update { it.copy(openDiagramId = null) }
    }

    fun selectHotspot(number: Int?) {
        localState.update { it.copy(selectedHotspotNumber = number) }
    }

    fun toggleShowHotspots() {
        localState.update { it.copy(showHotspots = !it.showHotspots) }
    }

    fun toggleBookmark(noteId: String) {
        viewModelScope.launch { repository.toggleBookmark(noteId) }
    }

    fun toggleRevised(noteId: String) {
        viewModelScope.launch { repository.toggleRevised(noteId) }
    }

    fun setQuizRegionFilter(region: AnatomyRegion?) {
        localState.update { it.copy(quizRegionFilter = region) }
    }

    fun setQuizLength(length: Int) {
        localState.update { it.copy(quizLength = length) }
    }

    fun startQuiz(regionOverride: AnatomyRegion? = localState.value.quizRegionFilter, customLength: Int? = null) {
        val pool = repository.getQuestionsForRegion(regionOverride).shuffled()
        val count = (customLength ?: localState.value.quizLength).coerceAtMost(pool.size)
        val picked = pool.take(count)
        if (picked.isEmpty()) return
        val title = regionOverride?.shortTitle ?: "Full Syllabus"
        localState.update {
            it.copy(
                selectedTab = MainTab.QUIZ,
                openNoteId = null,
                openDiagramId = null,
                activeQuiz = ActiveQuizState(title = title, questions = picked)
            )
        }
    }

    fun startMissedQuestionsQuiz() {
        val missedSet = uiState.value.missedQuestionIds
        val missedQuestions = repository.questions.filter { missedSet.contains(it.id) }.shuffled()
        if (missedQuestions.isEmpty()) return
        localState.update {
            it.copy(
                selectedTab = MainTab.QUIZ,
                openNoteId = null,
                openDiagramId = null,
                activeQuiz = ActiveQuizState(title = "Missed Review", questions = missedQuestions)
            )
        }
    }

    fun retryWrongFromCurrentQuiz() {
        val quiz = localState.value.activeQuiz ?: return
        val wrong = quiz.questions.filter { quiz.selectedAnswers[it.id] != it.correctIndex }
        if (wrong.isEmpty()) return
        localState.update {
            it.copy(activeQuiz = ActiveQuizState(title = "Retry Wrong", questions = wrong.shuffled()))
        }
    }

    fun answerCurrentQuestion(optionIndex: Int) {
        localState.update { state ->
            val quiz = state.activeQuiz ?: return@update state
            val q = quiz.currentQuestion ?: return@update state
            if (quiz.selectedAnswers.containsKey(q.id)) return@update state
            state.copy(
                activeQuiz = quiz.copy(selectedAnswers = quiz.selectedAnswers + (q.id to optionIndex))
            )
        }
    }

    fun advanceQuiz() {
        val quiz = localState.value.activeQuiz ?: return
        if (quiz.currentIndex + 1 < quiz.questions.size) {
            localState.update {
                it.copy(activeQuiz = quiz.copy(currentIndex = quiz.currentIndex + 1))
            }
        } else {
            val finishedQuiz = quiz.copy(isFinished = true)
            localState.update { it.copy(activeQuiz = finishedQuiz) }
            viewModelScope.launch {
                repository.recordQuizCompletion(
                    regionFilterLabel = finishedQuiz.title,
                    totalQuestions = finishedQuiz.questions.size,
                    correctAnswers = finishedQuiz.correctCount,
                    missedIds = finishedQuiz.missedIds,
                    correctIds = finishedQuiz.correctIds
                )
            }
        }
    }

    fun exitQuiz() {
        localState.update { it.copy(activeQuiz = null) }
    }

    fun setAboutDialogVisible(visible: Boolean) {
        localState.update { it.copy(showAboutDialog = visible) }
    }
}
