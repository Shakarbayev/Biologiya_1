package com.example.myapplication.ui.stats

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.example.myapplication.databinding.FragmentProgressBinding
import com.example.myapplication.ui.MainViewModel

class ProgressFragment : Fragment() {

    private var _binding: FragmentProgressBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MainViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProgressBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.userProgress.observe(viewLifecycleOwner) { progress ->
            val coursePercent = viewModel.getCourseProgressPercent()
            binding.tvCourseProgressPercent.text = "$coursePercent%"
            binding.progressBarCourse.progress = coursePercent

            binding.tvCompletedLessons.text = progress.completedLessons.size.toString()
            binding.tvMasteredLessons.text = progress.masteredLessons.size.toString()
            binding.tvQuizCount.text = progress.quizHistory.size.toString()

            val avgAccuracy = if (progress.quizHistory.isNotEmpty()) {
                progress.quizHistory.map { it.accuracy }.average().toInt()
            } else 0
            binding.tvAvgAccuracy.text = "$avgAccuracy%"
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
