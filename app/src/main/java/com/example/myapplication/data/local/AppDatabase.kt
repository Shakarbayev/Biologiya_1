package com.example.myapplication.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.myapplication.data.local.dao.*
import com.example.myapplication.data.local.entity.*

@Database(
    entities = [
        BookEntity::class,
        TopicEntity::class,
        PlanWeekEntity::class,
        DailyTaskEntity::class,
        QuizQuestionEntity::class,
        QuizResultEntity::class,
        MistakeEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun bookDao(): BookDao
    abstract fun topicDao(): TopicDao
    abstract fun planWeekDao(): PlanWeekDao
    abstract fun dailyTaskDao(): DailyTaskDao
    abstract fun quizQuestionDao(): QuizQuestionDao
    abstract fun quizResultDao(): QuizResultDao
    abstract fun mistakeDao(): MistakeDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "bio_sertifikat_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()

                INSTANCE = instance
                instance
            }
        }

        // Compatibility alias for older code
        fun getDatabase(context: Context): AppDatabase {
            return getInstance(context)
        }
    }
}
