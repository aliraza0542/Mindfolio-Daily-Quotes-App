package com.example.randomquotegenerator.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.randomquotegenerator.database.QuoteDatabase
import com.example.randomquotegenerator.model.Quote
import com.example.randomquotegenerator.repository.QuoteRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class QuoteViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: QuoteRepository
    private val _currentQuote = MutableStateFlow<Quote?>(null)
    val currentQuote: StateFlow<Quote?> = _currentQuote
    lateinit var allQuotes: Flow<List<Quote>>

    init {
        val quoteDao = QuoteDatabase.getDatabase(application).quoteDao()
        repository = QuoteRepository(quoteDao)
        allQuotes = repository.allQuotes
        loadInitialQuotes()
    }

    private fun loadInitialQuotes() {
        viewModelScope.launch {
            // Insert comprehensive quote collection
            val sampleQuotes = listOf(
                // Love Quotes
                Quote(quote = "Real love is not perfect, it is patient.", author = "Paulo Coelho", category = "Love"),
                Quote(quote = "You become home to someone you truly love.", author = "Maya Angelou", category = "Love"),
                Quote(quote = "Love grows more through understanding than attraction.", author = "Erich Fromm", category = "Love"),
                Quote(quote = "A caring heart speaks louder than beautiful words.", author = "Thich Nhat Hanh", category = "Love"),
                Quote(quote = "The best relationships feel peaceful, not confusing.", author = "Warsan Shire", category = "Love"),
                Quote(quote = "Love is choosing the same person again and again.", author = "Rupi Kaur", category = "Love"),
                Quote(quote = "Small acts of care create the strongest bonds.", author = "Mother Teresa", category = "Love"),
                Quote(quote = "True love survives distance, time, and difficulties.", author = "Nicholas Sparks", category = "Love"),
                Quote(quote = "Being understood is one of the deepest forms of love.", author = "Mark Groves", category = "Love"),
                Quote(quote = "Love is not possession; it is appreciation.", author = "Osho", category = "Love"),

                // Motivation Quotes
                Quote(quote = "Discipline takes you where motivation cannot.", author = "Jocko Willink", category = "Motivation"),
                Quote(quote = "Small progress every day becomes big success.", author = "Robin Sharma", category = "Motivation"),
                Quote(quote = "Your future is built by today's actions.", author = "Brian Tracy", category = "Motivation"),
                Quote(quote = "Hard work stays visible even after talent fails.", author = "John C. Maxwell", category = "Motivation"),
                Quote(quote = "Failure teaches faster than success.", author = "Seth Godin", category = "Motivation"),
                Quote(quote = "Consistency beats intensity.", author = "James Clear", category = "Motivation"),
                Quote(quote = "Dreams work only when you do.", author = "John C. Maxwell", category = "Motivation"),
                Quote(quote = "Confidence grows through action.", author = "Tony Robbins", category = "Motivation"),
                Quote(quote = "Every expert was once a beginner.", author = "Brian Tracy", category = "Motivation"),
                Quote(quote = "Do not stop until you are proud.", author = "Will Smith", category = "Motivation"),

                // Reading / Study Quotes
                Quote(quote = "Reading gives you a thousand lives.", author = "George R.R. Martin", category = "Reading"),
                Quote(quote = "Books are silent teachers.", author = "Jim Kwik", category = "Reading"),
                Quote(quote = "A reader sees farther than others.", author = "Paulo Coelho", category = "Reading"),
                Quote(quote = "Knowledge increases when shared.", author = "Sheryl Sandberg", category = "Reading"),
                Quote(quote = "Study now, enjoy success later.", author = "Matthew McConaughey", category = "Reading"),
                Quote(quote = "Reading sharpens the mind.", author = "Malcolm Gladwell", category = "Reading"),
                Quote(quote = "Education changes generations.", author = "Oprah Winfrey", category = "Reading"),
                Quote(quote = "One good book can change your thinking.", author = "Bill Gates", category = "Reading"),
                Quote(quote = "Learning never becomes useless.", author = "Robin Sharma", category = "Reading"),
                Quote(quote = "The more you read, the more clearly you think.", author = "William S. Burroughs", category = "Reading"),

                // Daily Life Quotes
                Quote(quote = "Peace comes from simple living.", author = "Thich Nhat Hanh", category = "Daily Life"),
                Quote(quote = "A calm mind makes better decisions.", author = "Naval Ravikant", category = "Daily Life"),
                Quote(quote = "Kindness costs nothing but changes everything.", author = "Catherine Pulsifer", category = "Daily Life"),
                Quote(quote = "Good habits build a good life.", author = "James Clear", category = "Daily Life"),
                Quote(quote = "Every day is a chance to improve.", author = "Buddha", category = "Daily Life"),
                Quote(quote = "Listen more than you speak.", author = "Steven Covey", category = "Daily Life"),
                Quote(quote = "Time is life spent slowly.", author = "Paulo Coelho", category = "Daily Life"),
                Quote(quote = "Gratitude makes ordinary moments meaningful.", author = "Brené Brown", category = "Daily Life"),
                Quote(quote = "Your attitude shapes your day.", author = "Wayne Dyer", category = "Daily Life"),
                Quote(quote = "Balance is the key to happiness.", author = "Jim George", category = "Daily Life"),

                // Friendship Quotes
                Quote(quote = "A true friend stays during hard times.", author = "Maya Angelou", category = "Friendship"),
                Quote(quote = "Friendship is built on trust.", author = "Stephen Covey", category = "Friendship"),
                Quote(quote = "Good friends make difficult days easier.", author = "Dolly Parton", category = "Friendship"),
                Quote(quote = "Real friends correct you with care.", author = "Proverbs", category = "Friendship"),
                Quote(quote = "Friendship grows through honesty.", author = "Simon Sinek", category = "Friendship"),
                Quote(quote = "A loyal friend is priceless.", author = "Unknown Author", category = "Friendship"),
                Quote(quote = "Friends are family we choose.", author = "Edna Buchanan", category = "Friendship"),
                Quote(quote = "Memories become special with friends.", author = "Diana, Princess of Wales", category = "Friendship"),
                Quote(quote = "True friendship survives distance.", author = "Christy Ann Martine", category = "Friendship"),
                Quote(quote = "A good friend understands your silence.", author = "Unknown Author", category = "Friendship"),

                // Success Quotes
                Quote(quote = "Success is earned, not given.", author = "Dwayne Johnson", category = "Success"),
                Quote(quote = "Patience is part of achievement.", author = "Naval Ravikant", category = "Success"),
                Quote(quote = "Successful people keep learning.", author = "Bill Gates", category = "Success"),
                Quote(quote = "Focus creates results.", author = "Gary Keller", category = "Success"),
                Quote(quote = "Excuses delay success.", author = "John Addison", category = "Success"),
                Quote(quote = "Effort always leaves a mark.", author = "Jeff Bezos", category = "Success"),
                Quote(quote = "Success begins with self-belief.", author = "Muhammad Ali", category = "Success"),
                Quote(quote = "Growth starts outside comfort zones.", author = "Tony Robbins", category = "Success"),
                Quote(quote = "Big goals require consistent work.", author = "Ed Mylett", category = "Success"),
                Quote(quote = "Success is a journey, not a moment.", author = "Steve Jobs", category = "Success"),

                // Self-Confidence Quotes
                Quote(quote = "Believe in yourself before expecting others to.", author = "Michael Jordan", category = "Self-Confidence"),
                Quote(quote = "Confidence grows by facing fears.", author = "Susan Jeffers", category = "Self-Confidence"),
                Quote(quote = "You are stronger than your doubts.", author = "Condoleezza Rice", category = "Self-Confidence"),
                Quote(quote = "Stop comparing your journey to others.", author = "Brené Brown", category = "Self-Confidence"),
                Quote(quote = "Self-respect attracts respect.", author = "Haruki Murakami", category = "Self-Confidence"),
                Quote(quote = "Your mindset shapes your reality.", author = "Carol Dweck", category = "Self-Confidence"),
                Quote(quote = "Trust your abilities.", author = "Ralph Waldo Emerson", category = "Self-Confidence"),
                Quote(quote = "Confidence is built through preparation.", author = "Muhammad Ali", category = "Self-Confidence"),
                Quote(quote = "You do not need approval to grow.", author = "Warsan Shire", category = "Self-Confidence"),
                Quote(quote = "Know your worth and protect your peace.", author = "Thema Davis", category = "Self-Confidence"),

                // Sad / Deep Quotes
                Quote(quote = "Some wounds stay invisible.", author = "Rupi Kaur", category = "Deep"),
                Quote(quote = "Silence often hides the deepest pain.", author = "Joni Mitchell", category = "Deep"),
                Quote(quote = "People change when they stop feeling valued.", author = "Mark Groves", category = "Deep"),
                Quote(quote = "Not every goodbye is spoken.", author = "Sylvia Plath", category = "Deep"),
                Quote(quote = "The strongest people hide their struggles.", author = "Warsan Shire", category = "Deep"),
                Quote(quote = "Memories can hurt more than reality.", author = "Unknown Author", category = "Deep"),
                Quote(quote = "Sometimes peace means letting go.", author = "Thich Nhat Hanh", category = "Deep"),
                Quote(quote = "Broken trust changes everything.", author = "C.S. Lewis", category = "Deep"),
                Quote(quote = "Pain teaches lessons comfort never could.", author = "Maya Angelou", category = "Deep"),
                Quote(quote = "Healing takes time and patience.", author = "Unknown Author", category = "Deep")
            )
            sampleQuotes.forEach { repository.insertQuote(it) }
        }
    }

    fun generateQuote(category: String? = null) {
        viewModelScope.launch {
            if (category != null && category != "All") {
                repository.getRandomQuoteByCategory(category).collect { quote ->
                    _currentQuote.value = quote
                }
            } else {
                repository.getRandomQuote().collect { quote ->
                    _currentQuote.value = quote
                }
            }
        }
    }
}
