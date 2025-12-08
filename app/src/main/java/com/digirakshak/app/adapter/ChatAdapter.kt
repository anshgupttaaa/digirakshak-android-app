package com.digirakshak.app.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.digirakshak.app.R
import com.digirakshak.app.databinding.ItemChatMessageBinding
import com.digirakshak.app.model.ChatMessage

class ChatAdapter(
    private val messages: List<ChatMessage>
) : RecyclerView.Adapter<ChatAdapter.ChatViewHolder>() {
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ChatViewHolder {
        val binding = ItemChatMessageBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ChatViewHolder(binding)
    }
    
    override fun onBindViewHolder(holder: ChatViewHolder, position: Int) {
        holder.bind(messages[position])
    }
    
    override fun getItemCount() = messages.size
    
    inner class ChatViewHolder(
        private val binding: ItemChatMessageBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        
        fun bind(message: ChatMessage) {
            binding.textViewMessage.text = message.text
            
            if (message.isUser) {
                (binding.root as? com.google.android.material.card.MaterialCardView)?.setCardBackgroundColor(
                    ContextCompat.getColor(binding.root.context, R.color.primary_cyan)
                )
                binding.textViewMessage.setTextColor(
                    ContextCompat.getColor(binding.root.context, R.color.white)
                )
                binding.textViewMessage.gravity = android.view.Gravity.END
            } else {
                (binding.root as? com.google.android.material.card.MaterialCardView)?.setCardBackgroundColor(
                    ContextCompat.getColor(binding.root.context, R.color.card_light)
                )
                binding.textViewMessage.setTextColor(
                    ContextCompat.getColor(binding.root.context, R.color.text_primary_light)
                )
                binding.textViewMessage.gravity = android.view.Gravity.START
            }
        }
    }
}

