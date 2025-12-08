package com.digirakshak.app.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.digirakshak.app.databinding.ItemCommentBinding
import com.digirakshak.app.model.Comment

class CommentAdapter(
    private val comments: List<Comment>,
    private val onCommentClick: (Comment) -> Unit
) : RecyclerView.Adapter<CommentAdapter.CommentViewHolder>() {
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CommentViewHolder {
        val binding = ItemCommentBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CommentViewHolder(binding)
    }
    
    override fun onBindViewHolder(holder: CommentViewHolder, position: Int) {
        holder.bind(comments[position])
    }
    
    override fun getItemCount() = comments.size
    
    inner class CommentViewHolder(
        private val binding: ItemCommentBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        
        fun bind(comment: Comment) {
            binding.textViewComment.text = comment.text
            binding.textViewAuthor.text = comment.author
            binding.textViewTime.text = comment.getTimeAgo()
            binding.textViewLikes.text = "Likes: ${comment.likes}"
            
            binding.root.setOnClickListener {
                onCommentClick(comment)
            }
        }
    }
}

