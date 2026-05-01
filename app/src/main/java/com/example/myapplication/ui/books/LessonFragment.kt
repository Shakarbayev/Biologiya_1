package com.example.myapplication.ui.books

import android.graphics.Typeface
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.appcompat.app.AlertDialog
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.myapplication.R
import com.example.myapplication.data.model.Lesson
import com.example.myapplication.databinding.FragmentLessonBinding
import com.example.myapplication.ui.MainViewModel
import com.google.gson.Gson

class LessonFragment : Fragment() {

    private var _binding: FragmentLessonBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MainViewModel by activityViewModels()
    private var lesson: Lesson? = null

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLessonBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val lessonJson = arguments?.getString("lesson_json")
        lesson = try {
            Gson().fromJson(lessonJson, Lesson::class.java)
        } catch (e: Exception) {
            null
        }

        lesson?.let { l ->
            binding.tvLessonTitle.text = l.title
            binding.tvExamRelevance.text = l.examRelevance
            binding.tvLessonText.text = l.lessonText

            l.keyPoints.forEach { point ->
                val tv = TextView(requireContext()).apply {
                    text = "• $point"
                    setPadding(0, 4, 0, 4)
                }
                binding.containerKeyPoints.addView(tv)
            }

            l.terms.forEach { term ->
                val tv = TextView(requireContext()).apply {
                    text = "${term.term}: ${term.definition}"
                    setPadding(0, 8, 0, 8)
                    setTypeface(null, Typeface.BOLD)
                }
                binding.containerTerms.addView(tv)
            }
        }

        binding.btnCompleteLesson.setOnClickListener {
            lesson?.let { l ->
                viewModel.completeLesson(l.id)
                showCompletionDialog()
            }
        }

        binding.btnStartQuiz.setOnClickListener {
            navigateToQuiz()
        }
    }

    private fun showCompletionDialog() {
        AlertDialog.Builder(requireContext())
            .setTitle("Mavzu tugadi! Endi mustahkamlaymizmi?")
            .setMessage("Siz bu darsni o'qib chiqdingiz. Endi 10 ta savol bilan o'zingizni tekshiring.")
            .setPositiveButton("Testni boshlash") { _, _ ->
                navigateToQuiz()
            }
            .setNegativeButton("Keyinroq", null)
            .show()
    }

    private fun navigateToQuiz() {
        lesson?.let { l ->
            val bundle = bundleOf(
                "lesson_id" to l.id,
                "grade" to l.grade,
                "difficulty" to "easy"
            )
            findNavController().navigate(R.id.navigation_quiz, bundle)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
