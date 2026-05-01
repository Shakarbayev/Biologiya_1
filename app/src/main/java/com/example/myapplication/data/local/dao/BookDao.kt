package com.example.myapplication.data.local.dao

import androidx.room.*
import com.example.myapplication.data.local.entity.BookEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface BookDao {

    @Query("SELECT * FROM books ORDER BY grade ASC")
    fun observeBooks(): Flow<List<BookEntity>>

    @Query("SELECT * FROM books WHERE id = :bookId LIMIT 1")
    suspend fun getBookById(bookId: String): BookEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertBooks(books: List<BookEntity>)

    @Query("UPDATE books SET pdfUrl = :pdfUrl, sourceName = :sourceName, isOfficialSource = :isOfficial, updatedAt = :updatedAt WHERE id = :bookId")
    suspend fun updatePdfUrl(
        bookId: String,
        pdfUrl: String,
        sourceName: String,
        isOfficial: Boolean,
        updatedAt: Long
    )

    @Query("UPDATE books SET localPdfPath = :path, isDownloaded = 1, updatedAt = :updatedAt WHERE id = :bookId")
    suspend fun updateDownloadedPdf(bookId: String, path: String, updatedAt: Long)

    @Query("UPDATE books SET lastPage = :page, progressPercent = :progress, updatedAt = :updatedAt WHERE id = :bookId")
    suspend fun updateReadingProgress(bookId: String, page: Int, progress: Int, updatedAt: Long)
}
