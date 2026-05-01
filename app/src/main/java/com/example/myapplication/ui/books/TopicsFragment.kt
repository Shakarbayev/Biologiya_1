package com.example.myapplication.ui.books

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.myapplication.R
import com.example.myapplication.databinding.FragmentTopicsBinding
import com.example.myapplication.ui.MainViewModel
import com.google.gson.Gson

class TopicsFragment : Fragment() {

    private var _binding: FragmentTopicsBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MainViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTopicsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val bookId = arguments?.getString("bookId")
        val grade = arguments?.getInt("grade") ?: 6
        
        val allLessons = viewModel.getLessonsForBook(grade)
        val filteredLessons = if (bookId != null) {
            allLessons.filter { it.bookId == bookId || it.grade == grade }
        } else {
            allLessons
        }

        viewModel.userProgress.observe(viewLifecycleOwner) { progress ->
            val adapter = TopicsAdapter(
                filteredLessons,
                progress.completedLessons,
                onReadClick = { lesson ->
                    val bundle = bundleOf("lesson_json" to Gson().toJson(lesson))
                    findNavController().navigate(R.id.action_topics_to_lesson, bundle)
                },
                onQuizClick = { lesson ->
                    val bundle = bundleOf(
                        "lesson_id" to lesson.id,
                        "grade" to lesson.grade,
                        "difficulty" to "easy"
                    )
                    findNavController().navigate(R.id.navigation_quiz, bundle)
                }
            )
            binding.rvTopics.adapter = adapter
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
