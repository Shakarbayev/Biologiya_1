package com.example.myapplication.ui.quiz

import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.RadioButton
import androidx.core.content.ContextCompat
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.myapplication.R
import com.example.myapplication.data.model.Question
import com.example.myapplication.data.model.QuizResult
import com.example.myapplication.data.repository.DataRepository
import com.example.myapplication.databinding.FragmentQuizBinding
import com.example.myapplication.ui.MainViewModel
import com.google.gson.Gson
import java.util.*

class QuizFragment : Fragment() {

    private var _binding: FragmentQuizBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MainViewModel by activityViewModels()
    private lateinit var repository: DataRepository

    private var questions: List<Question> = emptyList()
    private var currentIndex = 0
    private var correctCount = 0
    private var lessonId: String = ""
    private var difficulty: String = "easy"

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentQuizBinding.inflate(inflater, container, false)
        repository = DataRepository(requireContext())
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        lessonId = arguments?.getString("lesson_id") ?: ""
        val grade = arguments?.getInt("grade") ?: 6
        difficulty = arguments?.getString("difficulty") ?: "easy"

        // Load questions for the specific lesson
        val allQuestions = repository.getQuestions(grade)
        questions = allQuestions.filter { it.lessonId == lessonId }
        
        if (difficulty != "mixed") {
            questions = questions.filter { it.difficulty == difficulty }
        }
        
        questions = questions.shuffled().take(15)

        if (questions.isEmpty()) {
            // Fallback or show empty state
            findNavController().popBackStack()
            return
        }

        binding.pbQuiz.max = questions.size
        showQuestion()

        binding.btnNext.setOnClickListener {
            val checkedId = binding.rgOptions.checkedRadioButtonId
            if (checkedId == -1) return@setOnClickListener

            if (binding.btnNext.text == "Tekshirish") {
                checkAnswer(checkedId)
            } else {
                moveToNext()
            }
        }
    }

    private fun showQuestion() {
        val q = questions[currentIndex]
        binding.tvQuestionCount.text = "Savol: ${currentIndex + 1}/${questions.size}"
        binding.pbQuiz.progress = currentIndex
        binding.chipDifficulty.text = q.difficulty.replaceFirstChar { it.uppercase() }
        binding.tvQuestionText.text = q.questionText

        binding.rgOptions.clearCheck()
        binding.layoutExplanation.visibility = View.GONE
        binding.btnNext.text = "Tekshirish"

        // Update radio buttons
        for (i in 0 until 4) {
            val rb = binding.rgOptions.getChildAt(i) as RadioButton
            if (i < q.options.size) {
                rb.visibility = View.VISIBLE
                rb.text = q.options[i]
                rb.isEnabled = true
                rb.backgroundTintList = null
            } else {
                rb.visibility = View.GONE
            }
        }
    }

    private fun checkAnswer(checkedId: Int) {
        val q = questions[currentIndex]
        val selectedIndex = binding.rgOptions.indexOfChild(view?.findViewById(checkedId))
        val isCorrect = selectedIndex == q.correctIndex

        if (isCorrect) correctCount++

        // UI Feedback
        for (i in 0 until 4) {
            val rb = binding.rgOptions.getChildAt(i) as RadioButton
            rb.isEnabled = false
            if (i == q.correctIndex) {
                rb.backgroundTintList = ColorStateList.valueOf(ContextCompat.getColor(requireContext(), R.color.primary))
            } else if (i == selectedIndex) {
                rb.backgroundTintList = ColorStateList.valueOf(ContextCompat.getColor(requireContext(), R.color.error))
            }
        }

        binding.tvExplanation.text = q.explanation
        binding.layoutExplanation.visibility = View.VISIBLE
        binding.btnNext.text = if (currentIndex == questions.size - 1) "Tugatish" else "Keyingisi"
    }

    private fun moveToNext() {
        if (currentIndex < questions.size - 1) {
            currentIndex++
            showQuestion()
        } else {
            finishQuiz()
        }
    }

    private fun finishQuiz() {
        val accuracy = (correctCount.toFloat() / questions.size * 100).toInt()
        val result = QuizResult(
            id = UUID.randomUUID().toString(),
            lessonId = lessonId,
            correctCount = correctCount,
            totalCount = questions.size,
            accuracy = accuracy,
            difficulty = difficulty
        )
        viewModel.addQuizResult(result)

        val bundle = bundleOf("result_json" to Gson().toJson(result))
        findNavController().navigate(R.id.action_quiz_to_result, bundle)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
