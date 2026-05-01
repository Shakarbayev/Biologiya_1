package com.example.myapplication.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.myapplication.R
import com.example.myapplication.data.model.DailyTaskStatus
import com.example.myapplication.databinding.FragmentHomeBinding
import com.example.myapplication.ui.MainViewModel
import java.util.*

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MainViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.userProgress.observe(viewLifecycleOwner) { progress ->
            val percent = viewModel.getCourseProgressPercent()
            binding.progressBarCourse.progress = percent
            binding.tvCourseProgress.text = "Kurs progressi: $percent%"
            binding.tvTopicsCount.text = "Tugatilgan darslar: ${progress.completedLessons.size}"
            
            // Streak etc could be added here
        }

        binding.btnStartReading.setOnClickListener {
            // Navigate to the next lesson or lesson list
            findNavController().navigate(R.id.navigation_books)
        }

        binding.btnDoneToday.setOnClickListener {
            viewModel.markDailyTaskStatus(Date(), DailyTaskStatus.COMPLETED)
        }

        binding.btnWeeklyReport.setOnClickListener {
            findNavController().navigate(R.id.weeklyReportFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
