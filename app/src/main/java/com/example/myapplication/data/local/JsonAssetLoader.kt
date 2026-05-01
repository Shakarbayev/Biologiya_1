package com.example.myapplication.data.local

import android.content.Context
import com.example.myapplication.data.model.*
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import java.io.InputStreamReader

class JsonAssetLoader(private val context: Context) {
    private val gson = Gson()

    fun loadBooks(): List<Book> {
        return loadList<Book>("content/books.json")
    }

    fun loadTopics(): List<Topic> {
        return loadList<Topic>("content/topics.json")
    }

    fun loadQuestions(): List<Question> {
        return loadList<Question>("content/questions.json")
    }

    fun loadSourceLinks(): List<SourceLink> {
        return loadList<SourceLink>("content/source_links.json")
    }

    fun loadStudyPlan(): List<StudyPlan> {
        return loadList<StudyPlan>("content/study_plan.json")
    }

    private inline fun <reified T> loadList(path: String): List<T> {
        return try {
            context.assets.open(path).use { inputStream ->
                val reader = InputStreamReader(inputStream)
                val type = TypeToken.getParameterized(List::class.java, T::class.java).type
                gson.fromJson<List<T>>(reader, type) ?: emptyList()
            }
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }
}
