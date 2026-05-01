package com.example.myapplication.ui.books

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.R
import com.example.myapplication.data.model.Lesson
import com.example.myapplication.databinding.ItemTopicCardBinding

class TopicsAdapter(
    private val lessons: List<Lesson>,
    private val completedLessons: Set<String>,
    private val onReadClick: (Lesson) -> Unit,
    private val onQuizClick: (Lesson) -> Unit
) : RecyclerView.Adapter<TopicsAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemTopicCardBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemTopicCardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val lesson = lessons[position]
        holder.binding.tvTopicTitle.text = lesson.title
        holder.binding.tvTopicPages.text = "${lesson.pageStart}-${lesson.pageEnd} betlar"
        
        val isCompleted = completedLessons.contains(lesson.id)
        holder.binding.tvTopicStatus.text = if (isCompleted) "O'qilgan ✓" else "Boshlanmagan"
        holder.binding.tvTopicStatus.setTextColor(
            if (isCompleted) holder.itemView.context.getColor(R.color.primary)
            else holder.itemView.context.getColor(R.color.warning)
        )
        
        holder.binding.btnRead.setOnClickListener { onReadClick(lesson) }
        holder.binding.btnQuiz.setOnClickListener { onQuizClick(lesson) }
    }

    override fun getItemCount() = lessons.size
}
