package com.digirakshak.app.ui

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.digirakshak.app.R
import com.digirakshak.app.adapter.CommunityPostAdapter
import com.digirakshak.app.api.ApiClient
import com.digirakshak.app.databinding.ActivityCommunityBinding
import com.digirakshak.app.model.CommunityPost
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import java.io.File

class CommunityActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityCommunityBinding
    private lateinit var postAdapter: CommunityPostAdapter
    private val posts = mutableListOf<CommunityPost>()
    private var selectedImageUri: Uri? = null
    
    private val imagePickerLauncher = registerForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri ->
        if (uri != null) {
            selectedImageUri = uri
            binding.imageViewSelected.setImageURI(uri)
            binding.imageViewSelected.visibility = View.VISIBLE
            binding.btnRemoveImage.visibility = View.VISIBLE
        }
    }
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCommunityBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupRecyclerView()
        setupClickListeners()
        loadPosts()
        
        // Auto-refresh every 10 seconds for real-time updates
        startAutoRefresh()
    }
    
    private fun setupRecyclerView() {
        postAdapter = CommunityPostAdapter(
            posts,
            onPostClick = { post ->
                openPostDetails(post)
            },
            onLikeClick = { post ->
                likePost(post)
            },
            onCommentClick = { post ->
                openComments(post)
            }
        )
        binding.recyclerViewPosts.apply {
            layoutManager = LinearLayoutManager(this@CommunityActivity)
            adapter = postAdapter
        }
    }
    
    private fun setupClickListeners() {
        binding.btnPostWarning.setOnClickListener {
            if (binding.layoutPostForm.visibility == View.GONE) {
                showPostForm()
            } else {
                hidePostForm()
            }
        }
        
        binding.btnAddImage.setOnClickListener {
            imagePickerLauncher.launch("image/*")
        }
        
        binding.btnRemoveImage.setOnClickListener {
            selectedImageUri = null
            binding.imageViewSelected.visibility = View.GONE
            binding.btnRemoveImage.visibility = View.GONE
        }
        
        binding.btnSubmitPost.setOnClickListener {
            submitPost()
        }
        
        binding.btnCancelPost.setOnClickListener {
            hidePostForm()
        }
    }
    
    private fun showPostForm() {
        binding.layoutPostForm.visibility = View.VISIBLE
        binding.btnPostWarning.text = "Cancel"
    }
    
    private fun hidePostForm() {
        binding.layoutPostForm.visibility = View.GONE
        binding.btnPostWarning.text = "+ Post"
        binding.editTextTitle.setText("")
        binding.editTextContent.setText("")
        binding.editTextCategory.setText("")
        selectedImageUri = null
        binding.imageViewSelected.visibility = View.GONE
        binding.btnRemoveImage.visibility = View.GONE
    }
    
    private fun submitPost() {
        val title = binding.editTextTitle.text.toString().trim()
        val content = binding.editTextContent.text.toString().trim()
        val category = binding.editTextCategory.text.toString().trim()
        
        if (title.isEmpty() || content.isEmpty()) {
            Toast.makeText(this, "Please fill title and content", Toast.LENGTH_SHORT).show()
            return
        }
        
        binding.progressBar.visibility = View.VISIBLE
        
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val response = if (selectedImageUri != null) {
                    // Upload with image
                    uploadPostWithImage(title, content, category)
                } else {
                    // Upload text only
                    val createRequest = com.digirakshak.app.api.CreatePostRequest(
                        title = title,
                        content = content,
                        category = category.ifEmpty { "General" },
                        author = "Anonymous"
                    )
                    ApiClient.communityService.createPost(createRequest)
                }
                
                withContext(Dispatchers.Main) {
                    binding.progressBar.visibility = View.GONE
                    if (response.isSuccessful && response.body()?.success == true) {
                        Toast.makeText(this@CommunityActivity, "Post created successfully!", Toast.LENGTH_SHORT).show()
                        hidePostForm()
                        loadPosts() // Refresh list
                    } else {
                        Toast.makeText(this@CommunityActivity, "Failed to create post", Toast.LENGTH_SHORT).show()
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    binding.progressBar.visibility = View.GONE
                    Toast.makeText(this@CommunityActivity, "Error: ${e.message}", Toast.LENGTH_SHORT).show()
                    // Fallback: Add post locally for demo
                    addPostLocally(title, content, category)
                }
            }
        }
    }
    
    private suspend fun uploadPostWithImage(
        title: String,
        content: String,
        category: String
    ): retrofit2.Response<com.digirakshak.app.api.CommunityPostResponse> {
        return try {
            val imageFile = getImageFile(selectedImageUri!!)
            val requestFile = imageFile.asRequestBody("image/*".toMediaTypeOrNull())
            val imagePart = MultipartBody.Part.createFormData("image", imageFile.name, requestFile)
            
            val titleBody = title.toRequestBody("text/plain".toMediaTypeOrNull())
            val contentBody = content.toRequestBody("text/plain".toMediaTypeOrNull())
            val categoryBody = (category.ifEmpty { "General" }).toRequestBody("text/plain".toMediaTypeOrNull())
            val authorBody = "Anonymous".toRequestBody("text/plain".toMediaTypeOrNull())
            
            ApiClient.communityService.createPostWithImage(
                title = titleBody,
                content = contentBody,
                category = categoryBody,
                author = authorBody,
                image = imagePart
            )
        } catch (e: Exception) {
            throw e
        }
    }
    
    private fun getImageFile(uri: Uri): File {
        val inputStream = contentResolver.openInputStream(uri)
        val tempFile = File(cacheDir, "temp_image_${System.currentTimeMillis()}.jpg")
        inputStream?.use { input ->
            tempFile.outputStream().use { output ->
                input.copyTo(output)
            }
        }
        return tempFile
    }
    
    private fun addPostLocally(title: String, content: String, category: String) {
        val newPost = CommunityPost(
            id = "local_${System.currentTimeMillis()}",
            title = title,
            content = content,
            author = "Anonymous",
            upvotes = 0,
            category = category.ifEmpty { "General" },
            timestamp = System.currentTimeMillis(),
            imageUrl = selectedImageUri?.toString()
        )
        posts.add(0, newPost)
        postAdapter.notifyItemInserted(0)
        binding.recyclerViewPosts.scrollToPosition(0)
    }
    
    private fun loadPosts() {
        binding.progressBar.visibility = View.VISIBLE
        
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val response = ApiClient.communityService.getPosts(page = 1, limit = 50)
                
                withContext(Dispatchers.Main) {
                    binding.progressBar.visibility = View.GONE
                    if (response.isSuccessful && response.body()?.success == true && response.body()!!.posts.isNotEmpty()) {
                        posts.clear()
                        posts.addAll(response.body()!!.posts)
                        postAdapter.notifyDataSetChanged()
                    } else {
                        // Always show sample posts if backend unavailable or empty
                        loadSamplePosts()
                    }
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    binding.progressBar.visibility = View.GONE
                    // Always show sample posts if API fails
                    loadSamplePosts()
                }
            }
        }
    }
    
    private fun loadSamplePosts() {
        posts.clear()
        posts.addAll(listOf(
            CommunityPost(
                id = "1",
                title = "Lottery Scam Alert",
                content = "Received SMS claiming I won ₹50 lakh. Scanned with DigiRakshak - 95% fraud risk!",
                author = "Anonymous",
                upvotes = 45,
                category = "Lottery Scam",
                timestamp = System.currentTimeMillis() - 3600000,
                commentCount = 12
            ),
            CommunityPost(
                id = "2",
                title = "Fake KYC Update",
                content = "Got SMS saying KYC expired. Checked with bank - it's fake!",
                author = "User123",
                upvotes = 32,
                category = "Banking Scam",
                timestamp = System.currentTimeMillis() - 7200000,
                commentCount = 8
            )
        ))
        postAdapter.notifyDataSetChanged()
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
                        val index = posts.indexOfFirst { it.id == post.id }
                        if (index != -1) {
                            posts[index] = post.copy(upvotes = response.body()!!.totalLikes)
                            postAdapter.notifyItemChanged(index)
                        }
                    }
                }
            } catch (e: Exception) {
                // Fallback: Update locally
                val index = posts.indexOfFirst { it.id == post.id }
                if (index != -1) {
                    posts[index] = post.copy(upvotes = post.upvotes + 1)
                    postAdapter.notifyItemChanged(index)
                }
            }
        }
    }
    
    private fun openPostDetails(post: CommunityPost) {
        val intent = Intent(this, PostDetailsActivity::class.java).apply {
            putExtra("post_id", post.id)
            putExtra("post_title", post.title)
            putExtra("post_content", post.content)
            putExtra("post_author", post.author)
            putExtra("post_category", post.category)
            putExtra("post_upvotes", post.upvotes)
            putExtra("post_timestamp", post.timestamp)
            putExtra("post_image_url", post.imageUrl)
        }
        startActivity(intent)
    }
    
    private fun openComments(post: CommunityPost) {
        openPostDetails(post) // Open post details which shows comments
    }
    
    private fun startAutoRefresh() {
        android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(object : Runnable {
            override fun run() {
                loadPosts()
                android.os.Handler(android.os.Looper.getMainLooper()).postDelayed(this, 10000) // Refresh every 10 seconds
            }
        }, 10000)
    }
    
    override fun onDestroy() {
        super.onDestroy()
        // Stop auto-refresh
    }
}
