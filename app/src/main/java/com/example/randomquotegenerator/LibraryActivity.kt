package com.example.randomquotegenerator

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.randomquotegenerator.adapter.QuoteAdapter
import com.example.randomquotegenerator.databinding.ActivityLibraryBinding
import com.example.randomquotegenerator.model.Quote
import com.example.randomquotegenerator.viewmodel.QuoteViewModel
import kotlinx.coroutines.launch

class LibraryActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLibraryBinding
    private val viewModel: QuoteViewModel by viewModels()
    private lateinit var adapter: QuoteAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityLibraryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupRecyclerView()
        observeQuotes()
        setupButtons()
    }

    private fun setupButtons() {
        binding.btnHome.setOnClickListener {
            finish() // Go back to MainActivity
        }
    }

    private fun setupRecyclerView() {
        adapter = QuoteAdapter()
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter
    }

    private fun observeQuotes() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.allQuotes.collect { quotes ->
                    val groupedQuotes = groupQuotesByCategory(quotes)
                    adapter.submitList(groupedQuotes)
                }
            }
        }
    }

    private fun groupQuotesByCategory(quotes: List<Quote>): List<QuoteAdapter.QuoteItem> {
        val items = mutableListOf<QuoteAdapter.QuoteItem>()

        val categories = quotes.groupBy { it.category }

        categories.forEach { (category, categoryQuotes) ->
            // Add category header
            items.add(QuoteAdapter.QuoteItem.CategoryHeader(category))

            // Add quotes for this category
            categoryQuotes.forEach { quote ->
                items.add(QuoteAdapter.QuoteItem.QuoteListItem(quote))
            }
        }

        return items
    }
}
