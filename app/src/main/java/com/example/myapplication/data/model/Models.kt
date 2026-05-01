package com.example.myapplication.data.model

import com.google.gson.annotations.SerializedName

data class Book(
    val id: String,
    val title: String,
    val grade: Int,
    val totalLessons: Int = 0,
    val totalPages: Int = 0,
    val weeks: List<Int> = emptyList(),
    val description: String = "",
    val sourceUrl: String? = null,
    val sourceLinkId: String? = null
)

data class Topic(
    val id: String,
    val grade: Int = 0,
    val bookId: String = "",
    val week: Int = 0,
    val moduleId: String = "",
    val title: String = "",
    val shortGoal: String = "",
    val estimatedMinutes: Int = 0,
    val importance: String = "",
    val examRelevance: String = "",
    val lessonText: String = "",
    val keyPoints: List<String> = emptyList(),
    val terms: List<Term> = emptyList(),
    val miniChecks: List<String> = emptyList(),
    val nextLessonId: String? = null,
    val pageStart: Int = 0,
    val pageEnd: Int = 0,
    val readingChecklist: List<String> = emptyList(),
    val afterReadingQuizCount: Int = 0
)

typealias Lesson = Topic

data class Term(
    val term: String,
    val definition: String
)

data class Question(
    val id: String,
    val lessonId: String = "",
    @SerializedName("topicId") val topicId: String = "",
    val grade: Int = 0,
    val topic: String = "",
    val difficulty: String = "easy",
    val type: String = "single_choice",
    val questionText: String = "",
    @SerializedName("question") val question: String = "",
    val options: List<String> = emptyList(),
    val correctIndex: Int = 0,
    val explanation: String = "",
    val wrongAnswerExplanations: Map<String, String>? = null,
    val examSkill: String? = null
)

data class QuizResult(
    val id: String,
    val lessonId: String = "",
    @SerializedName("topicId") val topicId: String = "",
    val correctCount: Int = 0,
    val totalCount: Int = 0,
    @SerializedName("correct") val correct: Int = 0,
    @SerializedName("total") val total: Int = 0,
    val accuracy: Int = 0,
    val percent: Int = 0,
    val difficulty: String = "easy",
    val timestamp: Long = System.currentTimeMillis()
)

data class AppProgress(
    val completedLessons: MutableSet<String> = mutableSetOf(),
    val masteredLessons: MutableSet<String> = mutableSetOf(),
    val dailyTicks: MutableMap<String, DailyTaskStatus> = mutableMapOf(),
    val quizHistory: MutableList<QuizResult> = mutableListOf(),
    val mistakesIds: MutableSet<String> = mutableSetOf(),
    var currentStreak: Int = 0,
    var lastActiveDate: String? = null,
    val completedTopics: MutableSet<String> = mutableSetOf(),
    val mistakes: MutableSet<String> = mutableSetOf()
)

typealias UserProgress = AppProgress

enum class DailyTaskStatus {
    NOT_STARTED, IN_PROGRESS, COMPLETED, MISSED, CAUGHT_UP
}

data class WeeklyReport(
    val weekNumber: Int,
    val startDate: String,
    val endDate: String,
    val completedTasks: Int = 0,
    val totalTasks: Int = 0,
    val completedLessons: Int = 0,
    val masteredLessons: Int = 0,
    val quizCount: Int = 0,
    val totalQuestions: Int = 0,
    val correctAnswers: Int = 0,
    val accuracy: Int = 0,
    val easyAccuracy: Int = 0,
    val mediumAccuracy: Int = 0,
    val hardAccuracy: Int = 0,
    val mistakesAdded: Int = 0,
    val mistakesMastered: Int = 0,
    val strongTopics: List<String> = emptyList(),
    val weakTopics: List<String> = emptyList(),
    val recommendation: String = ""
)

data class WeekPlan(
    val weekNumber: Int,
    val title: String = "",
    val focus: String = "",
    val tasks: List<String> = emptyList(),
    val targetLessonIds: List<String> = emptyList(),
    val week: Int = 0,
    val bookId: String = "",
    val pages: String = "",
    val topics: String = "",
    val testTarget: Int = 0
)

typealias StudyPlan = WeekPlan

data class SourceLink(
    val id: String,
    val bookId: String? = null,
    val title: String = "",
    val type: String = "",
    val url: String = "",
    val sourceName: String = "",
    val isOfficial: Boolean = false,
    val openMode: String = ""
)
