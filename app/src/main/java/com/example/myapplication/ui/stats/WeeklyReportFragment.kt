package com.example.myapplication.ui.stats

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.myapplication.R
import com.example.myapplication.data.model.DailyTaskStatus
import com.example.myapplication.databinding.FragmentWeeklyReportBinding
import com.example.myapplication.ui.MainViewModel

class WeeklyReportFragment : Fragment() {

    private var _binding: FragmentWeeklyReportBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MainViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentWeeklyReportBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.userProgress.observe(viewLifecycleOwner) { progress ->
            // In a real app, we'd filter progress for the current week
            val totalQuestions = progress.quizHistory.sumOf { it.totalCount }
            val totalCorrect = progress.quizHistory.sumOf { it.correctCount }
            val accuracy = if (totalQuestions > 0) (totalCorrect * 100 / totalQuestions) else 0

            binding.tvWeeklyAccuracy.text = "$accuracy%"
            binding.tvCompletedLessonsCount.text = progress.completedLessons.size.toString()
            binding.tvMistakesFixed.text = "0" // Placeholder for mastered mistakes

            binding.tvWeekTitle.text = "Haftalik Hisobot"
        }

        binding.btnNextWeek.setOnClickListener {
            findNavController().navigate(R.id.navigation_home)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
