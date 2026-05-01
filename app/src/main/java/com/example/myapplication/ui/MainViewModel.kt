package com.example.myapplication.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.model.*
import com.example.myapplication.data.repository.DataRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = DataRepository(application)
    private val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

    private val _userProgress = MutableLiveData<UserProgress>()
    val userProgress: LiveData<UserProgress> = _userProgress

    private val _books = MutableLiveData<List<Book>>()
    val books: LiveData<List<Book>> = _books

    private val _weekPlans = MutableLiveData<List<WeekPlan>>()
    val weekPlans: LiveData<List<WeekPlan>> = _weekPlans
    
    private val _sourceLinks = MutableLiveData<List<SourceLink>>()
    val sourceLinks: LiveData<List<SourceLink>> = _sourceLinks

    private val _topics = MutableLiveData<List<Topic>>()
    val topics: LiveData<List<Topic>> = _topics

    init {
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch(Dispatchers.IO) {
            val progress = repository.getUserProgress()
            _userProgress.postValue(progress)
            
            val booksList = repository.getBooks()
            _books.postValue(booksList)

            val plans = repository.getWeekPlans()
            _weekPlans.postValue(plans)
            
            val sources = repository.getSourceLinks()
            _sourceLinks.postValue(sources)

            // Load all topics/lessons from all grades
            val allTopics = mutableListOf<Topic>()
            for (grade in listOf(6, 7, 9, 10, 11)) {
                allTopics.addAll(repository.getLessons(grade))
            }
            _topics.postValue(allTopics)
        }
    }

    fun getLessonsForBook(grade: Int): List<Lesson> {
        return repository.getLessons(grade)
    }

    fun completeLesson(lessonId: String) {
        val currentProgress = _userProgress.value ?: UserProgress()
        currentProgress.completedLessons.add(lessonId)
        saveProgress(currentProgress)
    }

    fun addQuizResult(result: QuizResult) {
        val currentProgress = _userProgress.value ?: UserProgress()
        currentProgress.quizHistory.add(result)
        
        if (result.accuracy >= 90 || (result.difficulty == "hard" && result.accuracy >= 80)) {
            currentProgress.masteredLessons.add(result.lessonId)
        }
        
        saveProgress(currentProgress)
    }

    fun markDailyTaskStatus(date: Date, status: DailyTaskStatus) {
        val dateStr = sdf.format(date)
        val currentProgress = _userProgress.value ?: UserProgress()
        currentProgress.dailyTicks[dateStr] = status
        saveProgress(currentProgress)
    }

    private fun saveProgress(progress: UserProgress) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.saveUserProgress(progress)
            _userProgress.postValue(progress)
        }
    }

    fun getCourseProgressPercent(): Int {
        val progress = _userProgress.value ?: return 0
        val totalLessons = 280 
        
        val compRatio = (progress.completedLessons.size.toFloat() / totalLessons) * 50
        val mastRatio = (progress.masteredLessons.size.toFloat() / totalLessons) * 30
        
        val completedDays = progress.dailyTicks.values.count { it == DailyTaskStatus.COMPLETED || it == DailyTaskStatus.CAUGHT_UP }
        val dailyRatio = (completedDays.toFloat() / 90) * 20
        
        return (compRatio + mastRatio + dailyRatio).toInt().coerceIn(0, 100)
    }
}
