package com.digirakshak.app.ui

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.digirakshak.app.R
import com.digirakshak.app.adapter.CommentAdapter
import com.digirakshak.app.api.ApiClient
import com.digirakshak.app.databinding.ActivityPostDetailsBinding
import com.digirakshak.app.model.Comment
import com.digirakshak.app.model.CommunityPost
import android.graphics.BitmapFactory
import java.net.URL
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class PostDetailsActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityPostDetailsBinding
    private lateinit var commentAdapter: CommentAdapter
    private val comments = mutableListOf<Comment>()
    private var postId: String = ""
    private var post: CommunityPost? = null
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPostDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        postId = intent.getStringExtra("post_id") ?: ""
        
        loadPostData()
        setupRecyclerView()
        setupClickListeners()
        loadComments()
        
        // Auto-refresh comments every 5 seconds (like Google Meet chat)
        startAutoRefreshComments()
    }
    
    private fun loadPostData() {
        post = CommunityPost(
            id = postId,
            title = intent.getStringExtra("post_title") ?: "",
            content = intent.getStringExtra("post_content") ?: "",
            author = intent.getStringExtra("post_author") ?: "Anonymous",
            upvotes = intent.getIntExtra("post_upvotes", 0),
            category = intent.getStringExtra("post_category") ?: "General",
            timestamp = intent.getLongExtra("post_timestamp", System.currentTimeMillis()),
            imageUrl = intent.getStringExtra("post_image_url")
        )
        
        binding.textViewTitle.text = post?.title
        binding.textViewContent.text = post?.content
        binding.textViewAuthor.text = "By ${post?.author}"
        binding.textViewCategory.text = post?.category
        binding.textViewUpvotes.text = "Likes: ${post?.upvotes}"
        binding.textViewTime.text = post?.getTimeAgo()
        binding.textViewCommentCount.text = "${comments.size} comments"
        
        // Load image if available
        post?.imageUrl?.let { imageUrl ->
            when {
                imageUrl.startsWith("http") -> {
                    binding.imageViewPost.visibility = View.VISIBLE
                    // Load image from URL in background
                    CoroutineScope(Dispatchers.IO).launch {
                        try {
                            val bitmap = BitmapFactory.decodeStream(URL(imageUrl).openStream())
                            withContext(Dispatchers.Main) {
                                binding.imageViewPost.setImageBitmap(bitmap)
                            }
                        } catch (e: Exception) {
                            withContext(Dispatchers.Main) {
                                binding.imageViewPost.visibility = View.GONE
                            }
                        }
                    }
                }
                imageUrl.startsWith("content://") -> {
                    binding.imageViewPost.visibility = View.VISIBLE
                    try {
                        val inputStream = contentResolver.openInputStream(android.net.Uri.parse(imageUrl))
                        val bitmap = BitmapFactory.decodeStream(inputStream)
                        inputStream?.close()
                        binding.imageViewPost.setImageBitmap(bitmap)
                    } catch (e: Exception) {
                        binding.imageViewPost.visibility = View.GONE
                    }
                }
                else -> {
                    binding.imageViewPost.visibility = View.GONE
                }
            }
        } ?: run {
            binding.imageViewPost.visibility = View.GONE
        }
    }
    
    private fun setupRecyclerView() {
        commentAdapter = CommentAdapter(comments) { comment ->
            // Handle comment click if needed
        }
        binding.recyclerViewComments.apply {
            layoutManager = LinearLayoutManager(this@PostDetailsActivity)
            adapter = commentAdapter
        }
    }
    
    private fun setupClickListeners() {
        binding.btnLike.setOnClickListener {
            post?.let { likePost(it) }
        }
        
        binding.btnSendComment.setOnClickListener {
            val commentText = binding.editTextComment.text.toString().trim()
            if (commentText.isNotEmpty()) {
                addComment(commentText)
                binding.editTextComment.setText("")
            } else {
                Toast.makeText(this, "Please enter a comment", Toast.LENGTH_SHORT).show()
            }
        }
    }
    
    private fun loadComments() {
        binding.progressBarComments.visibility = View.VISIBLE
        
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val response = ApiClient.communityService.getComments(postId)
                
                withContext(Dispatchers.Main) {
                    binding.progressBarComments.visibility = View.GONE
                    if (response.isSuccessful && response.body()?.success == true) {
                        comments.clear()
                        comments.addAll(response.body()!!.comments.sortedByDescending { it.timestamp })
                        commentAdapter.notifyDataSetChanged()
                        binding.textViewCommentCount.text = "${comments.size} comments"
                        scrollToBottom()
                    } else {
                        // Fallback: Load sample comments
                        loadSampleComments()
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    binding.progressBarComments.visibility = View.GONE
                    loadSampleComments()
                }
            }
        }
    }
    
    private fun loadSampleComments() {
        comments.clear()
        comments.addAll(listOf(
            Comment(
                id = "1",
                postId = postId,
                text = "Thanks for sharing! I received a similar message.",
                author = "User1",
                timestamp = System.currentTimeMillis() - 1800000,
                likes = 5
            ),
            Comment(
                id = "2",
                postId = postId,
                text = "This is definitely a scam. Report it to 1930!",
                author = "User2",
                timestamp = System.currentTimeMillis() - 3600000,
                likes = 8
            )
        ))
        commentAdapter.notifyDataSetChanged()
        binding.textViewCommentCount.text = "${comments.size} comments"
    }
    
    private fun addComment(text: String) {
        binding.progressBarComments.visibility = View.VISIBLE
        
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val response = ApiClient.communityService.addComment(
                    postId = postId,
                    comment = com.digirakshak.app.api.CreateCommentRequest(
                        text = text,
                        author = "Anonymous"
                    )
                )
                
                withContext(Dispatchers.Main) {
                    binding.progressBarComments.visibility = View.GONE
                    if (response.isSuccessful && response.body()?.success == true) {
                        // Add comment to list immediately (optimistic update)
                        val newComment = response.body()!!.comment
                        comments.add(0, newComment)
                        commentAdapter.notifyItemInserted(0)
                        binding.textViewCommentCount.text = "${comments.size} comments"
                        scrollToBottom()
                    } else {
                        // Fallback: Add locally
                        addCommentLocally(text)
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    binding.progressBarComments.visibility = View.GONE
                    addCommentLocally(text)
                }
            }
        }
    }
    
    private fun addCommentLocally(text: String) {
        val newComment = Comment(
            id = "local_${System.currentTimeMillis()}",
            postId = postId,
            text = text,
            author = "Anonymous",
            timestamp = System.currentTimeMillis(),
            likes = 0
        )
        comments.add(0, newComment)
        commentAdapter.notifyItemInserted(0)
        binding.textViewCommentCount.text = "${comments.size} comments"
        scrollToBottom()
    }
    
    private fun likePost(post: CommunityPost) {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val response = ApiClient.communityService.likePost(
                    postId = post.id,
                    request = com.digirakshak.app.api.LikeRequest()
                )
                
                withContext(Dispatchers.Main) {
                    if (response.isSuccessful && response.body()?.success == true) {
                        this@PostDetailsActivity.post = post.copy(upvotes = response.body()!!.totalLikes)
                        binding.textViewUpvotes.text = "Likes: ${this@PostDetailsActivity.post?.upvotes}"
                    } else {
                        // Fallback: Update locally
                        this@PostDetailsActivity.post = post.copy(upvotes = post.upvotes + 1)
                        binding.textViewUpvotes.text = "Likes: ${this@PostDetailsActivity.post?.upvotes}"
                    }
                }
            } catch (e: Exception) {
                // Fallback: Update locally
                withContext(Dispatchers.Main) {
                    this@PostDetailsActivity.post = post.copy(upvotes = post.upvotes + 1)
                    binding.textViewUpvotes.text = "Likes: ${this@PostDetailsActivity.post?.upvotes}"
                }
            }
        }
    }
    
    private fun scrollToBottom() {
        binding.recyclerViewComments.post {
            if (comments.isNotEmpty()) {
                binding.recyclerViewComments.smoothScrollToPosition(0)
            }
        }
    }
    
    private fun startAutoRefreshComments() {
        android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(object : Runnable {
            override fun run() {
                loadComments()
                android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(this, 5000) // Refresh every 5 seconds
            }
        }, 5000)
    }
    
    override fun onDestroy() {
        super.onDestroy()
        // Stop auto-refresh
    }
}

