package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "note_progress")
data class NoteProgressEntity(
    @PrimaryKey val noteId: String,
    val isBookmarked: Boolean = false,
    val isRevised: Boolean = false,
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "quiz_attempts")
data class QuizAttemptEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val regionFilter: String,
    val totalQuestions: Int,
    val correctAnswers: Int,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "missed_questions")
data class MissedQuestionEntity(
    @PrimaryKey val questionId: String,
    val lastMissedAt: Long = System.currentTimeMillis()
)
