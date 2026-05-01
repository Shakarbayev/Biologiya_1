package com.example.myapplication.data.repository

import android.content.Context
import com.example.myapplication.data.model.*
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.io.File

class DataRepository(private val context: Context) {
    private val gson = Gson()

    // Assets Content
    fun getBooks(): List<Book> = loadFromAssets("content/books.json")
    fun getLessons(grade: Int): List<Lesson> = loadFromAssets("content/lessons_grade_$grade.json")
    fun getQuestions(grade: Int): List<Question> = loadFromAssets("content/questions_grade_$grade.json")
    fun getSourceLinks(): List<SourceLink> = loadFromAssets("content/source_links.json")
    fun getWeekPlans(): List<WeekPlan> = loadFromAssets("content/study_plan.json")

    private inline fun <reified T> loadFromAssets(fileName: String): T {
        return try {
            val json = context.assets.open(fileName).bufferedReader().use { it.readText() }
            gson.fromJson(json, object : TypeToken<T>() {}.type)
        } catch (e: Exception) {
            when (T::class) {
                List::class -> emptyList<Any>() as T
                else -> throw e
            }
        }
    }

    // Progress Persistence
    private val progressFile = File(context.filesDir, "user_progress.json")
    
    fun getUserProgress(): UserProgress {
        if (!progressFile.exists()) return UserProgress()
        return try {
            gson.fromJson(progressFile.readText(), UserProgress::class.java)
        } catch (e: Exception) {
            UserProgress()
        }
    }

    fun saveUserProgress(progress: UserProgress) {
        progressFile.writeText(gson.toJson(progress))
    }

    // Weekly Reports
    private val reportsFile = File(context.filesDir, "weekly_reports.json")

    fun getWeeklyReports(): List<WeeklyReport> {
        if (!reportsFile.exists()) return emptyList()
        return try {
            gson.fromJson(reportsFile.readText(), object : TypeToken<List<WeeklyReport>>() {}.type)
        } catch (e: Exception) {
            emptyList()
        }
    }

    fun saveWeeklyReport(report: WeeklyReport) {
        val reports = getWeeklyReports().toMutableList()
        reports.removeAll { it.weekNumber == report.weekNumber }
        reports.add(report)
        reportsFile.writeText(gson.toJson(reports))
    }
}
