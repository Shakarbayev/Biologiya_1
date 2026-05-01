package com.example.myapplication.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import com.example.myapplication.data.model.AppProgress
import com.example.myapplication.data.model.DailyTaskStatus
import com.example.myapplication.data.model.QuizResult
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "bio_progress")

class ProgressStore(private val context: Context) {
    private val gson = Gson()

    companion object {
        private val COMPLETED_TOPICS = stringSetPreferencesKey("completed_topics")
        private val DAILY_TICKS = stringPreferencesKey("daily_ticks")
        private val QUIZ_RESULTS = stringPreferencesKey("quiz_results")
        private val MISTAKES = stringSetPreferencesKey("mistakes")
    }

    val progressFlow: Flow<AppProgress> = context.dataStore.data.map { preferences ->
        val completedTopics = preferences[COMPLETED_TOPICS] ?: emptySet()
        val dailyTicksJson = preferences[DAILY_TICKS] ?: "{}"
        val quizResultsJson = preferences[QUIZ_RESULTS] ?: "[]"
        val mistakes = preferences[MISTAKES] ?: emptySet()

        val dailyTicks: Map<String, Boolean> = gson.fromJson(dailyTicksJson, object : TypeToken<Map<String, Boolean>>() {}.type)
        val quizResults: List<QuizResult> = gson.fromJson(quizResultsJson, object : TypeToken<List<QuizResult>>() {}.type)

        AppProgress(
            completedLessons = mutableSetOf(),
            masteredLessons = mutableSetOf(),
            dailyTicks = dailyTicks.mapValues { if (it.value) DailyTaskStatus.COMPLETED else DailyTaskStatus.NOT_STARTED }.toMutableMap(),
            quizHistory = quizResults.toMutableList(),
            mistakesIds = mutableSetOf(),
            currentStreak = 0,
            lastActiveDate = null,
            completedTopics = completedTopics.toMutableSet(),
            mistakes = mistakes.toMutableSet()
        )
    }

    suspend fun markTopicCompleted(topicId: String) {
        context.dataStore.edit { preferences ->
            val current = preferences[COMPLETED_TOPICS] ?: emptySet()
            preferences[COMPLETED_TOPICS] = current + topicId
        }
    }

    suspend fun toggleDailyTick(date: String, completed: Boolean) {
        context.dataStore.edit { preferences ->
            val dailyTicksJson = preferences[DAILY_TICKS] ?: "{}"
            val dailyTicks: MutableMap<String, Boolean> = gson.fromJson(dailyTicksJson, object : TypeToken<MutableMap<String, Boolean>>() {}.type) ?: mutableMapOf()
            dailyTicks[date] = completed
            preferences[DAILY_TICKS] = gson.toJson(dailyTicks)
        }
    }

    suspend fun saveQuizResult(result: QuizResult) {
        context.dataStore.edit { preferences ->
            val quizResultsJson = preferences[QUIZ_RESULTS] ?: "[]"
            val quizResults: MutableList<QuizResult> = gson.fromJson(quizResultsJson, object : TypeToken<MutableList<QuizResult>>() {}.type) ?: mutableListOf()
            quizResults.add(result)
            preferences[QUIZ_RESULTS] = gson.toJson(quizResults)
        }
    }

    suspend fun addMistake(questionId: String) {
        context.dataStore.edit { preferences ->
            val current = preferences[MISTAKES] ?: emptySet()
            preferences[MISTAKES] = current + questionId
        }
    }
    
    suspend fun removeMistake(questionId: String) {
        context.dataStore.edit { preferences ->
            val current = preferences[MISTAKES] ?: emptySet()
            preferences[MISTAKES] = current - questionId
        }
    }
}
