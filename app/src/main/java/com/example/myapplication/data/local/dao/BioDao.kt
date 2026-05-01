package com.example.myapplication.data.local.dao

import androidx.room.*
import com.example.myapplication.data.local.entity.*
import kotlinx.coroutines.flow.Flow

@Dao
interface BioDao {
    // Books
    @Query("SELECT * FROM books ORDER BY grade ASC")
    fun getAllBooks(): Flow<List<BookEntity>>

    @Query("SELECT * FROM books WHERE id = :id")
    suspend fun getBookById(id: String): BookEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBooks(books: List<BookEntity>)

    @Update
    suspend fun updateBook(book: BookEntity)

    @Query("UPDATE books SET lastPage = :page, updatedAt = :timestamp WHERE id = :bookId")
    suspend fun updateLastPage(bookId: String, page: Int, timestamp: Long = System.currentTimeMillis())

    @Query("SELECT * FROM books ORDER BY updatedAt DESC LIMIT 1")
    fun getLastReadBook(): Flow<BookEntity?>

    // Plan
    @Query("SELECT * FROM plan_weeks ORDER BY weekNumber ASC")
    fun getFullPlan(): Flow<List<PlanWeekEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPlanWeeks(weeks: List<PlanWeekEntity>)

    @Query("SELECT * FROM daily_tasks WHERE weekNumber = :weekNumber")
    fun getDailyTasksForWeek(weekNumber: Int): Flow<List<DailyTaskEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDailyTasks(tasks: List<DailyTaskEntity>)

    @Update
    suspend fun updateDailyTask(task: DailyTaskEntity)

    // Quizzes & Mistakes
    @Query("SELECT * FROM questions WHERE topicId = :topicId")
    suspend fun getQuestionsByTopic(topicId: String): List<QuizQuestionEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuestions(questions: List<QuizQuestionEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuizResult(result: QuizResultEntity)

    @Query("SELECT * FROM mistakes WHERE isMastered = 0")
    fun getActiveMistakes(): Flow<List<MistakeEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMistake(mistake: MistakeEntity)

    @Update
    suspend fun updateMistake(mistake: MistakeEntity)
}
