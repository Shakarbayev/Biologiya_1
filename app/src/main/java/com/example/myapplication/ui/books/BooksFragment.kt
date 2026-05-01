package com.example.myapplication.ui.books

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.example.myapplication.R
import com.example.myapplication.databinding.FragmentBooksBinding
import com.example.myapplication.ui.MainViewModel

class BooksFragment : Fragment() {

    private var _binding: FragmentBooksBinding? = null
    private val binding get() = _binding!!

    private val viewModel: MainViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBooksBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.books.observe(viewLifecycleOwner) { books ->
            val adapter = BooksAdapter(
                books,
                onTopicsClick = { book ->
                    val bundle = Bundle().apply { 
                        putString("bookId", book.id)
                        putInt("grade", book.grade)
                    }
                    findNavController().navigate(R.id.action_books_to_topics, bundle)
                },
                onSourceClick = { book ->
                    viewModel.sourceLinks.value?.find { it.id == book.sourceLinkId }?.let { source ->
                        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(source.url))
                        startActivity(intent)
                    } ?: run {
                        Toast.makeText(context, "Manba topilmadi", Toast.LENGTH_SHORT).show()
                    }
                }
            )
            binding.rvBooks.adapter = adapter
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
