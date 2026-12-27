package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface AnatomyDao {
    @Query("SELECT * FROM note_progress")
    fun observeNoteProgress(): Flow<List<NoteProgressEntity>>

    @Query("SELECT * FROM note_progress WHERE noteId = :noteId LIMIT 1")
    suspend fun getNoteProgress(noteId: String): NoteProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertNoteProgress(entity: NoteProgressEntity)

    @Query("SELECT * FROM quiz_attempts ORDER BY timestamp DESC")
    fun observeQuizAttempts(): Flow<List<QuizAttemptEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuizAttempt(attempt: QuizAttemptEntity)

    @Query("SELECT * FROM missed_questions ORDER BY lastMissedAt DESC")
    fun observeMissedQuestions(): Flow<List<MissedQuestionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun markQuestionMissed(entity: MissedQuestionEntity)

    @Query("DELETE FROM missed_questions WHERE questionId = :questionId")
    suspend fun clearMissedQuestion(questionId: String)
}
