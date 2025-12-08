package com.digirakshak.app.adapter

import android.graphics.BitmapFactory
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.digirakshak.app.databinding.ItemCommunityPostBinding
import com.digirakshak.app.model.CommunityPost
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.net.URL

class CommunityPostAdapter(
    private val posts: List<CommunityPost>,
    private val onPostClick: (CommunityPost) -> Unit,
    private val onLikeClick: (CommunityPost) -> Unit,
    private val onCommentClick: (CommunityPost) -> Unit
) : RecyclerView.Adapter<CommunityPostAdapter.PostViewHolder>() {
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val binding = ItemCommunityPostBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return PostViewHolder(binding)
    }
    
    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        holder.bind(posts[position])
    }
    
    override fun getItemCount() = posts.size
    
    inner class PostViewHolder(
        private val binding: ItemCommunityPostBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        
        fun bind(post: CommunityPost) {
            binding.textViewTitle.text = post.title
            binding.textViewContent.text = post.content
            binding.textViewAuthor.text = "By ${post.author}"
            binding.textViewUpvotes.text = "Likes: ${post.upvotes}"
            binding.textViewCategory.text = post.category
            binding.textViewTime.text = post.getTimeAgo()
            binding.textViewCommentCount.text = "Comments: ${post.commentCount}"
            
            // Load image if available
            post.imageUrl?.let { imageUrl ->
                if (imageUrl.startsWith("http")) {
                    binding.imageViewPost.visibility = android.view.View.VISIBLE
                    // Load image from URL in background
                    CoroutineScope(Dispatchers.IO).launch {
                        try {
                            val bitmap = BitmapFactory.decodeStream(URL(imageUrl).openStream())
                            withContext(Dispatchers.Main) {
                                binding.imageViewPost.setImageBitmap(bitmap)
                            }
                        } catch (e: Exception) {
                            withContext(Dispatchers.Main) {
                                binding.imageViewPost.visibility = android.view.View.GONE
                            }
                        }
                    }
                } else if (imageUrl.startsWith("content://")) {
                    binding.imageViewPost.visibility = android.view.View.VISIBLE
                    try {
                        val inputStream = binding.root.context.contentResolver.openInputStream(android.net.Uri.parse(imageUrl))
                        val bitmap = BitmapFactory.decodeStream(inputStream)
                        inputStream?.close()
                        binding.imageViewPost.setImageBitmap(bitmap)
                    } catch (e: Exception) {
                        binding.imageViewPost.visibility = android.view.View.GONE
                    }
                } else {
                    binding.imageViewPost.visibility = android.view.View.GONE
                }
            } ?: run {
                binding.imageViewPost.visibility = android.view.View.GONE
            }
            
            binding.root.setOnClickListener {
                onPostClick(post)
            }
            
            binding.btnLike.setOnClickListener {
                onLikeClick(post)
            }
            
            binding.btnComment.setOnClickListener {
                onCommentClick(post)
            }
        }
    }
}

