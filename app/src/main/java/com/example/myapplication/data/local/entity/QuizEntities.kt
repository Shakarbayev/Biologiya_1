package com.example.myapplication.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "questions")
data class QuizQuestionEntity(
    @PrimaryKey val id: String,
    val topicId: String,
    val category: String,
    val questionText: String,
    val optionA: String,
    val optionB: String,
    val optionC: String,
    val optionD: String,
    val correctAnswer: String, // A, B, C, D
    val explanation: String,
    val difficulty: String, // Oson, Orta, Qiyin
    val type: String // MULTIPLE_CHOICE, OPEN, CALCULATION
)

@Entity(tableName = "quiz_results")
data class QuizResultEntity(
    @PrimaryKey val id: String,
    val topicId: String,
    val correctCount: Int,
    val wrongCount: Int,
    val totalCount: Int,
    val percent: Int,
    val difficulty: String,
    val estimatedScore: String,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "mistakes")
data class MistakeEntity(
    @PrimaryKey val id: String,
    val questionId: String,
    val topicTitle: String,
    val myAnswer: String,
    val correctAnswer: String,
    val explanation: String,
    var reviewCount: Int = 0,
    var isMastered: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
    var reviewDate: Long = System.currentTimeMillis()
)
