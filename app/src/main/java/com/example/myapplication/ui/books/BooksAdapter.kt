package com.example.myapplication.ui.books

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplication.data.model.Book
import com.example.myapplication.databinding.ItemBookCardBinding

class BooksAdapter(
    private val books: List<Book>,
    private val onTopicsClick: (Book) -> Unit,
    private val onSourceClick: (Book) -> Unit
) : RecyclerView.Adapter<BooksAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemBookCardBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemBookCardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val book = books[position]
        holder.binding.tvBookTitle.text = book.title
        holder.binding.tvBookInfo.text = "${book.totalPages} bet • ${book.weeks.joinToString("-")}-hafta"
        
        // Placeholder progress
        holder.binding.pbBookProgress.progress = 0
        holder.binding.tvBookProgressText.text = "Progress: 0%"
        
        holder.binding.btnTopics.setOnClickListener { onTopicsClick(book) }
        holder.binding.btnOpenSource.setOnClickListener { onSourceClick(book) }
    }

    override fun getItemCount() = books.size
}
