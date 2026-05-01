package com.example.myapplication.ui.quiz

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.data.model.Question
import com.example.myapplication.data.model.Topic
import com.example.myapplication.databinding.ItemMistakeCardBinding

class MistakesAdapter(
    private val mistakes: List<Question>,
    private val topics: List<Topic>,
    private val onMasteredClick: (Question) -> Unit
) : RecyclerView.Adapter<MistakesAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemMistakeCardBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemMistakeCardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val question = mistakes[position]
        val topic = topics.find { it.id == (if (question.lessonId.isNotEmpty()) question.lessonId else question.topicId) }
        
        holder.binding.tvMistakeTopic.text = "Mavzu: ${topic?.title ?: "Noma'lum"}"
        holder.binding.tvMistakeQuestion.text = if (question.questionText.isNotEmpty()) question.questionText else question.question
        holder.binding.tvMistakeCorrect.text = "To'g'ri javob: ${question.options.getOrNull(question.correctIndex)}"
        holder.binding.tvMistakeExplanation.text = "Tushuntirish: ${question.explanation}"
        
        holder.binding.btnMastered.setOnClickListener { onMasteredClick(question) }
    }

    override fun getItemCount() = mistakes.size
}
