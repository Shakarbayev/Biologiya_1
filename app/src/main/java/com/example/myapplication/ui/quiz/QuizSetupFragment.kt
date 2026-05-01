package com.example.myapplication.ui.quiz

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.myapplication.R
import com.example.myapplication.databinding.FragmentQuizSetupBinding
import com.example.myapplication.ui.MainViewModel
import com.google.android.material.chip.Chip

class QuizSetupFragment : Fragment() {

    private var _binding: FragmentQuizSetupBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MainViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentQuizSetupBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val topicId = arguments?.getString("topic_id") ?: arguments?.getString("topicId")
        val mode = arguments?.getString("mode") ?: "mixed"

        if (topicId != null) {
            val topic = viewModel.topics.value?.find { it.id == topicId }
            binding.tvSetupTopic.text = topic?.title ?: "Aralash"
        } else {
            binding.tvSetupTopic.text = when(mode) {
                "mistakes" -> "Xatolar testi"
                "weekly" -> "Haftalik test"
                else -> "Aralash milliy sertifikat testi"
            }
        }

        binding.btnStartQuiz.setOnClickListener {
            val difficulty = binding.chipGroupDifficulty.findViewById<Chip>(binding.chipGroupDifficulty.checkedChipId)?.text?.toString() ?: "Aralash"
            val count = binding.chipGroupCount.findViewById<Chip>(binding.chipGroupCount.checkedChipId)?.text?.toString()?.toIntOrNull() ?: 15

            val bundle = Bundle().apply {
                putString("lesson_id", topicId)
                putString("topicId", topicId)
                putString("mode", mode)
                putString("difficulty", difficulty.lowercase())
                putInt("count", count)
            }
            findNavController().navigate(R.id.action_quizSetup_to_quiz, bundle)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
