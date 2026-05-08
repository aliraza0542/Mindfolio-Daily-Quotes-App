package com.example.randomquotegenerator

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.randomquotegenerator.databinding.ActivityMainBinding
import com.example.randomquotegenerator.viewmodel.QuoteViewModel
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: QuoteViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        setupButtons()
        observeQuote()
        generateNewQuote() // Load initial quote
    }


    private fun setupButtons() {
        binding.btnRefresh.setOnClickListener {
            generateNewQuote() // Refresh shows a new random quote
        }

        binding.btnLibrary.setOnClickListener {
            // Navigate to library
            startActivity(Intent(this, LibraryActivity::class.java))
        }
    }

    private fun generateNewQuote() {
        viewModel.generateQuote(null) // Always generate random quote from all categories
    }

    private fun observeQuote() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.currentQuote.collect { quote ->
                    quote?.let {
                        binding.txtQuote.text = it.quote
                        binding.txtAuthor.text = getString(R.string.author_prefix, it.author)
                    }
                }
            }
        }
    }
}

