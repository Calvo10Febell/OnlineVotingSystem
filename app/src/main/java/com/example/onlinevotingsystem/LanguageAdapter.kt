package com.example.onlinevotingsystem

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.onlinevotingsystem.databinding.ItemLanguageOptionBinding

class LanguageAdapter(private val onClick: (ProgrammingLanguage) -> Unit) :
    ListAdapter<ProgrammingLanguage, LanguageAdapter.LanguageViewHolder>(LanguageDiffCallback()) {

    private var votedLanguageId: String? = null

    fun setVotedLanguageId(votedId: String?) {
        this.votedLanguageId = votedId
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LanguageViewHolder {
        val binding = ItemLanguageOptionBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return LanguageViewHolder(binding)
    }

    override fun onBindViewHolder(holder: LanguageViewHolder, position: Int) {
        val language = getItem(position)
        holder.bind(language, votedLanguageId)
    }

    inner class LanguageViewHolder(private val binding: ItemLanguageOptionBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(language: ProgrammingLanguage, currentVotedId: String?) {
            binding.tvLanguageName.text = language.name

            // FIX 1: Use 'voteCount'
            binding.tvVoteCount.text = language.voteCount.toString()

            val isVoted = language.id == currentVotedId

            if (isVoted) {
                // Ensure your root view in item_language_option.xml is a CardView for this to work
                binding.root.setCardBackgroundColor(Color.parseColor("#E0F7FA"))
            } else {
                binding.root.setCardBackgroundColor(Color.WHITE)
            }

            binding.root.setOnClickListener {
                onClick(language)
            }
        }
    }
}

class LanguageDiffCallback : DiffUtil.ItemCallback<ProgrammingLanguage>() {
    override fun areItemsTheSame(oldItem: ProgrammingLanguage, newItem: ProgrammingLanguage): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(oldItem: ProgrammingLanguage, newItem: ProgrammingLanguage): Boolean {
        // FIX 2: Use 'voteCount'
        return oldItem.name == newItem.name && oldItem.voteCount == newItem.voteCount
    }
}