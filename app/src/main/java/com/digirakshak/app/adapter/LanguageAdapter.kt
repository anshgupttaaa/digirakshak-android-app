package com.digirakshak.app.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.digirakshak.app.R
import com.digirakshak.app.databinding.ItemLanguageBinding
import com.digirakshak.app.utils.LanguageManager

class LanguageAdapter(
    private val languages: List<LanguageManager.Language>,
    private val onLanguageSelected: (LanguageManager.Language) -> Unit
) : RecyclerView.Adapter<LanguageAdapter.LanguageViewHolder>() {
    
    private var selectedLanguage: LanguageManager.Language? = null
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LanguageViewHolder {
        val binding = ItemLanguageBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return LanguageViewHolder(binding)
    }
    
    override fun onBindViewHolder(holder: LanguageViewHolder, position: Int) {
        holder.bind(languages[position])
    }
    
    override fun getItemCount() = languages.size
    
    inner class LanguageViewHolder(
        private val binding: ItemLanguageBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        
        fun bind(language: LanguageManager.Language) {
            binding.textViewLanguageName.text = language.displayName
            binding.textViewLanguageCode.text = language.code.uppercase()
            
            val isSelected = selectedLanguage == language
            (binding.root as? com.google.android.material.card.MaterialCardView)?.setCardBackgroundColor(
                ContextCompat.getColor(
                    binding.root.context,
                    if (isSelected) R.color.primary_cyan else R.color.card_light
                )
            )
            binding.textViewLanguageName.setTextColor(
                ContextCompat.getColor(
                    binding.root.context,
                    if (isSelected) R.color.white else R.color.text_primary_light
                )
            )
            
            binding.root.setOnClickListener {
                selectedLanguage = language
                onLanguageSelected(language)
                notifyDataSetChanged()
            }
        }
    }
}

