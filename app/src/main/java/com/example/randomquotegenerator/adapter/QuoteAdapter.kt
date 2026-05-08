package com.example.randomquotegenerator.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.randomquotegenerator.R
import com.example.randomquotegenerator.model.Quote

class QuoteAdapter : ListAdapter<QuoteAdapter.QuoteItem, RecyclerView.ViewHolder>(QuoteDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return when (viewType) {
            VIEW_TYPE_HEADER -> HeaderViewHolder(
                LayoutInflater.from(parent.context).inflate(R.layout.item_category_header, parent, false)
            )
            VIEW_TYPE_QUOTE -> QuoteViewHolder(
                LayoutInflater.from(parent.context).inflate(R.layout.item_quote, parent, false)
            )
            else -> throw IllegalArgumentException("Unknown view type")
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        when (val item = getItem(position)) {
            is QuoteItem.CategoryHeader -> (holder as HeaderViewHolder).bind(item.category)
            is QuoteItem.QuoteListItem -> (holder as QuoteViewHolder).bind(item.quote)
        }
    }

    override fun getItemViewType(position: Int): Int {
        return when (getItem(position)) {
            is QuoteItem.CategoryHeader -> VIEW_TYPE_HEADER
            is QuoteItem.QuoteListItem -> VIEW_TYPE_QUOTE
        }
    }

    class HeaderViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val categoryText: TextView = itemView.findViewById(R.id.categoryText)

        fun bind(category: String) {
            categoryText.text = category
        }
    }

    class QuoteViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val quoteText: TextView = itemView.findViewById(R.id.quoteText)
        private val authorText: TextView = itemView.findViewById(R.id.authorText)

        fun bind(quote: Quote) {
            quoteText.text = "\"${quote.quote}\""
            authorText.text = "— ${quote.author}"
        }
    }

    sealed class QuoteItem {
        data class CategoryHeader(val category: String) : QuoteItem()
        data class QuoteListItem(val quote: Quote) : QuoteItem()
    }

    companion object {
        private const val VIEW_TYPE_HEADER = 0
        private const val VIEW_TYPE_QUOTE = 1
    }
}

class QuoteDiffCallback : DiffUtil.ItemCallback<QuoteAdapter.QuoteItem>() {
    override fun areItemsTheSame(oldItem: QuoteAdapter.QuoteItem, newItem: QuoteAdapter.QuoteItem): Boolean {
        return when {
            oldItem is QuoteAdapter.QuoteItem.CategoryHeader && newItem is QuoteAdapter.QuoteItem.CategoryHeader ->
                oldItem.category == newItem.category
            oldItem is QuoteAdapter.QuoteItem.QuoteListItem && newItem is QuoteAdapter.QuoteItem.QuoteListItem ->
                oldItem.quote.id == newItem.quote.id
            else -> false
        }
    }

    override fun areContentsTheSame(oldItem: QuoteAdapter.QuoteItem, newItem: QuoteAdapter.QuoteItem): Boolean {
        return oldItem == newItem
    }
}
