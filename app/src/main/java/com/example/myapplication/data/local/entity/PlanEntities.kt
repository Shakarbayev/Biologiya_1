package com.example.myapplication.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "plan_weeks")
data class PlanWeekEntity(
    @PrimaryKey val weekNumber: Int,
    val title: String,
    val bookId: String,
    val startPage: Int,
    val endPage: Int,
    val mainTopics: String,
    val weeklyGoal: String,
    val testTarget: Int,
    val problemTarget: Int,
    var progress: Int = 0
)

@Entity(tableName = "daily_tasks")
data class DailyTaskEntity(
    @PrimaryKey val id: String,
    val weekNumber: Int,
    val dayName: String,
    val studyTime: String,
    val taskTitle: String,
    val taskDescription: String,
    val targetPages: String,
    val targetTests: Int,
    val isCompleted: Boolean = false
)
