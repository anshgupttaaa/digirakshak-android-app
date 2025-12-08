package com.digirakshak.app.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.digirakshak.app.databinding.ItemSmsBinding
import com.digirakshak.app.model.SMSMessage

class SMSListAdapter(
    private val onItemClick: (SMSMessage) -> Unit
) : ListAdapter<SMSMessage, SMSListAdapter.SMSViewHolder>(SMSDiffCallback()) {
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SMSViewHolder {
        val binding = ItemSmsBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return SMSViewHolder(binding)
    }
    
    override fun onBindViewHolder(holder: SMSViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
    
    inner class SMSViewHolder(
        private val binding: ItemSmsBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        
        fun bind(sms: SMSMessage) {
            binding.textViewSender.text = sms.sender
            binding.textViewBody.text = sms.body
            binding.textViewDate.text = sms.getFormattedDate()
            
            binding.root.setOnClickListener {
                onItemClick(sms)
            }
        }
    }
    
    class SMSDiffCallback : DiffUtil.ItemCallback<SMSMessage>() {
        override fun areItemsTheSame(oldItem: SMSMessage, newItem: SMSMessage): Boolean {
            return oldItem.id == newItem.id
        }
        
        override fun areContentsTheSame(oldItem: SMSMessage, newItem: SMSMessage): Boolean {
            return oldItem == newItem
        }
    }
}

