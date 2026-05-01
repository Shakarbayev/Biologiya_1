package com.example.myapplication.ui.reader

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.local.dao.BookDao
import com.example.myapplication.data.local.entity.BookEntity
import kotlinx.coroutines.launch

class ReaderViewModel(private val bookDao: BookDao) : ViewModel() {

    suspend fun getBook(bookId: String): BookEntity? {
        return bookDao.getBookById(bookId)
    }

    fun updateProgress(bookId: String, page: Int, progress: Int) {
        viewModelScope.launch {
            bookDao.updateReadingProgress(bookId, page, progress, System.currentTimeMillis())
        }
    }
}

class ReaderViewModelFactory(private val bookDao: BookDao) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ReaderViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ReaderViewModel(bookDao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
