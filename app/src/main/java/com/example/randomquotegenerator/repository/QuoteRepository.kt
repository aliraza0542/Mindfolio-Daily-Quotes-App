package com.example.randomquotegenerator.repository

import com.example.randomquotegenerator.database.QuoteDao
import com.example.randomquotegenerator.model.Quote
import kotlinx.coroutines.flow.Flow

class QuoteRepository(private val quoteDao: QuoteDao) {

    val allQuotes: Flow<List<Quote>> = quoteDao.getAllQuotes()

    val categories: Flow<List<String>> = quoteDao.getCategories()

    fun getRandomQuoteByCategory(category: String): Flow<Quote?> {
        return quoteDao.getRandomQuoteByCategory(category)
    }

    fun getRandomQuote(): Flow<Quote?> {
        return quoteDao.getRandomQuote()
    }

    suspend fun insertQuote(quote: Quote) {
        quoteDao.insertQuote(quote)
    }
}
