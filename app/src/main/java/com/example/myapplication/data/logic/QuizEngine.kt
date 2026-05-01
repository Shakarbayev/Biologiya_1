package com.example.myapplication.data.logic

import com.example.myapplication.data.model.Question

class QuizEngine(private val allQuestions: List<Question>) {

    fun getQuestionsForTopic(topicId: String, difficulty: String? = null, count: Int = 15): List<Question> {
        val filtered = allQuestions.filter { it.topicId == topicId }
            .let { list ->
                if (difficulty == null || difficulty == "mixed" || difficulty == "Aralash") list
                else list.filter { it.difficulty.lowercase() == difficulty.lowercase() }
            }
        return filtered.shuffled().take(count)
    }

    fun getWeeklyQuiz(weekNumber: Int, count: Int = 30, topicsInWeek: List<String>): List<Question> {
        return allQuestions.filter { it.topicId in topicsInWeek }
            .shuffled()
            .take(count)
    }

    fun getMistakeQuiz(mistakeIds: Set<String>, count: Int = 20): List<Question> {
        return allQuestions.filter { it.id in mistakeIds }
            .shuffled()
            .take(count)
    }

    fun getNationalCertificateSimulation(count: Int = 45): List<Question> {
        // Typically a mix of all categories and difficulties
        return allQuestions.shuffled().take(count)
    }
}
