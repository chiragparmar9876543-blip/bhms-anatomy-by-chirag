package com.example.data

import com.example.data.local.AnatomyDao
import com.example.data.local.MissedQuestionEntity
import com.example.data.local.NoteProgressEntity
import com.example.data.local.QuizAttemptEntity
import com.example.data.model.AnatomyDiagram
import com.example.data.model.AnatomyNote
import com.example.data.model.AnatomyRegion
import com.example.data.model.McqQuestion
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class AnatomyRepository(private val dao: AnatomyDao) {
    val notes: List<AnatomyNote> = AnatomyNotesData.allNotes
    val diagrams: List<AnatomyDiagram> = AnatomyDiagramsData.allDiagrams
    val questions: List<McqQuestion> = AnatomyMcqsData.allQuestions

    val noteProgressMap: Flow<Map<String, NoteProgressEntity>> =
        dao.observeNoteProgress().map { list -> list.associateBy { it.noteId } }

    val quizAttempts: Flow<List<QuizAttemptEntity>> = dao.observeQuizAttempts()

    val missedQuestionIds: Flow<Set<String>> =
        dao.observeMissedQuestions().map { list -> list.map { it.questionId }.toSet() }

    fun getNoteById(id: String): AnatomyNote? = notes.find { it.id == id }

    fun getDiagramById(id: String): AnatomyDiagram? = diagrams.find { it.id == id }

    fun getQuestionsForRegion(region: AnatomyRegion?): List<McqQuestion> {
        return if (region == null) questions else questions.filter { it.region == region }
    }

    suspend fun toggleBookmark(noteId: String) {
        val current = dao.getNoteProgress(noteId)
        val updated = NoteProgressEntity(
            noteId = noteId,
            isBookmarked = !(current?.isBookmarked ?: false),
            isRevised = current?.isRevised ?: false,
            updatedAt = System.currentTimeMillis()
        )
        dao.upsertNoteProgress(updated)
    }

    suspend fun toggleRevised(noteId: String) {
        val current = dao.getNoteProgress(noteId)
        val updated = NoteProgressEntity(
            noteId = noteId,
            isBookmarked = current?.isBookmarked ?: false,
            isRevised = !(current?.isRevised ?: false),
            updatedAt = System.currentTimeMillis()
        )
        dao.upsertNoteProgress(updated)
    }

    suspend fun recordQuizCompletion(
        regionFilterLabel: String,
        totalQuestions: Int,
        correctAnswers: Int,
        missedIds: List<String>,
        correctIds: List<String>
    ) {
        dao.insertQuizAttempt(
            QuizAttemptEntity(
                regionFilter = regionFilterLabel,
                totalQuestions = totalQuestions,
                correctAnswers = correctAnswers,
                timestamp = System.currentTimeMillis()
            )
        )
        val now = System.currentTimeMillis()
        missedIds.forEach { qId ->
            dao.markQuestionMissed(MissedQuestionEntity(questionId = qId, lastMissedAt = now))
        }
        correctIds.forEach { qId ->
            dao.clearMissedQuestion(qId)
        }
    }
}
