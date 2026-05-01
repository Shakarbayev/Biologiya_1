package com.example.myapplication.ui.quiz

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.myapplication.R
import com.example.myapplication.data.model.QuizResult
import com.example.myapplication.databinding.FragmentResultBinding
import com.google.gson.Gson

class ResultFragment : Fragment() {

    private var _binding: FragmentResultBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentResultBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val resultJson = arguments?.getString("result_json")
        val result = try {
            Gson().fromJson(resultJson, QuizResult::class.java)
        } catch (e: Exception) {
            null
        }

        result?.let { r ->
            binding.tvScorePercent.text = "${r.accuracy}%"
            binding.tvScoreFraction.text = "${r.correctCount}/${r.totalCount} to'g'ri javob"

            when {
                r.accuracy >= 90 -> {
                    binding.tvResultStatus.text = "Ajoyib!"
                    binding.tvMasteryMsg.text = "Mavzu o'zlashtirildi! Siz keyingi darsga o'tishingiz mumkin."
                }
                r.accuracy >= 70 -> {
                    binding.tvResultStatus.text = "Yaxshi!"
                    binding.tvMasteryMsg.text = "Natija yomon emas, lekin hard quiz bilan mustahkamlashni tavsiya qilamiz."
                }
                else -> {
                    binding.tvResultStatus.text = "Harakat qiling!"
                    binding.tvMasteryMsg.text = "Mavzuni qayta o'qib, xatolaringiz ustida ishlashingizni so'raymiz."
                }
            }
        }

        binding.btnRetry.setOnClickListener {
            findNavController().popBackStack()
        }

        binding.btnBackToHome.setOnClickListener {
            findNavController().navigate(R.id.navigation_home)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
