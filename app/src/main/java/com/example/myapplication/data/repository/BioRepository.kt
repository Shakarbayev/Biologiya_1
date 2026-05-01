package com.example.myapplication.data.repository

import com.example.myapplication.data.local.dao.BookDao
import com.example.myapplication.data.local.entity.*
import kotlinx.coroutines.flow.Flow

class BioRepository(private val bookDao: BookDao) {
    
    val allBooks: Flow<List<BookEntity>> = bookDao.observeBooks()

    suspend fun getBookById(id: String) = bookDao.getBookById(id)
    
    suspend fun updateReadingProgress(bookId: String, page: Int, progress: Int) {
        bookDao.updateReadingProgress(bookId, page, progress, System.currentTimeMillis())
    }

    suspend fun upsertBooks(books: List<BookEntity>) {
        bookDao.upsertBooks(books)
    }

    suspend fun updatePdfUrl(bookId: String, url: String, source: String, isOfficial: Boolean) {
        bookDao.updatePdfUrl(bookId, url, source, isOfficial, System.currentTimeMillis())
    }
}
