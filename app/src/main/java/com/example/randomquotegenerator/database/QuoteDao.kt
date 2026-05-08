package com.example.randomquotegenerator.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.randomquotegenerator.model.Quote
import kotlinx.coroutines.flow.Flow

@Dao
interface QuoteDao {
    @Query("SELECT * FROM quotes WHERE category = :category ORDER BY RANDOM() LIMIT 1")
    fun getRandomQuoteByCategory(category: String): Flow<Quote?>

    @Query("SELECT * FROM quotes ORDER BY RANDOM() LIMIT 1")
    fun getRandomQuote(): Flow<Quote?>

    @Insert
    suspend fun insertQuote(quote: Quote)

    @Query("SELECT * FROM quotes")
    fun getAllQuotes(): Flow<List<Quote>>

    @Query("SELECT DISTINCT category FROM quotes")
    fun getCategories(): Flow<List<String>>
}
