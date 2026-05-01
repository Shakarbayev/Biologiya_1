package com.example.myapplication.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "books")
data class BookEntity(
    @PrimaryKey val id: String,
    val title: String,
    val grade: Int,
    val totalPages: Int,
    val pdfUrl: String?,
    val sourceName: String?,
    val localPdfPath: String?,
    val isDownloaded: Boolean,
    val isOfficialSource: Boolean,
    val lastPage: Int,
    val completedPages: Int,
    val progressPercent: Int,
    val updatedAt: Long
)
