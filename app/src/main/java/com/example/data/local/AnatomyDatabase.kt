package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        NoteProgressEntity::class,
        QuizAttemptEntity::class,
        MissedQuestionEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AnatomyDatabase : RoomDatabase() {
    abstract fun anatomyDao(): AnatomyDao

    companion object {
        @Volatile
        private var INSTANCE: AnatomyDatabase? = null

        fun getInstance(context: Context): AnatomyDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AnatomyDatabase::class.java,
                    "bhms_anatomy_db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
