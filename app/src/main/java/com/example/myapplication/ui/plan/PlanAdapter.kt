package com.example.myapplication.ui.plan

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.data.model.WeekPlan
import com.example.myapplication.databinding.ItemWeekCardBinding

class PlanAdapter(
    private val items: List<WeekPlan>,
    private val onWeekClick: (WeekPlan) -> Unit
) : RecyclerView.Adapter<PlanAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemWeekCardBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemWeekCardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items[position]
        holder.binding.tvWeekNumber.text = "${item.weekNumber}-hafta"
        holder.binding.tvBookTitle.text = item.title
        holder.binding.tvPages.text = item.focus
        holder.binding.tvTopics.text = "Vazifalar: ${item.tasks.size}"
        
        holder.binding.btnOpenWeek.setOnClickListener { onWeekClick(item) }
    }

    override fun getItemCount() = items.size
}
