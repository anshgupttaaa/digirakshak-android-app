package com.digirakshak.app.api

import com.digirakshak.app.model.CommunityPost
import com.digirakshak.app.model.Comment
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.Response
import retrofit2.http.*

interface CommunityService {
    
    // Get all posts
    @GET("api/community/posts")
    suspend fun getPosts(
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 20
    ): Response<CommunityPostsResponse>
    
    // Create new post (text only)
    @POST("api/community/posts")
    suspend fun createPost(
        @Body post: CreatePostRequest
    ): Response<CommunityPostResponse>
    
    // Upload post with image
    @Multipart
    @POST("api/community/posts/upload")
    suspend fun createPostWithImage(
        @Part("title") title: RequestBody,
        @Part("content") content: RequestBody,
        @Part("category") category: RequestBody,
        @Part("author") author: RequestBody,
        @Part image: MultipartBody.Part
    ): Response<CommunityPostResponse>
    
    // Like/Unlike post
    @POST("api/community/posts/{postId}/like")
    suspend fun likePost(
        @Path("postId") postId: String,
        @Body request: LikeRequest
    ): Response<LikeResponse>
    
    // Get comments for a post
    @GET("api/community/posts/{postId}/comments")
    suspend fun getComments(
        @Path("postId") postId: String
    ): Response<CommentsResponse>
    
    // Add comment
    @POST("api/community/posts/{postId}/comments")
    suspend fun addComment(
        @Path("postId") postId: String,
        @Body comment: CreateCommentRequest
    ): Response<CommentResponse>
    
    // Delete comment
    @DELETE("api/community/comments/{commentId}")
    suspend fun deleteComment(
        @Path("commentId") commentId: String
    ): Response<DeleteResponse>
}

// Request/Response Models
data class CreatePostRequest(
    val title: String,
    val content: String,
    val category: String,
    val author: String = "Anonymous"
)

data class CommunityPostsResponse(
    val success: Boolean,
    val posts: List<CommunityPost>,
    val total: Int,
    val page: Int
)

data class CommunityPostResponse(
    val success: Boolean,
    val post: CommunityPost
)

data class LikeRequest(
    val userId: String = "user_${System.currentTimeMillis()}"
)

data class LikeResponse(
    val success: Boolean,
    val liked: Boolean,
    val totalLikes: Int
)

data class CommentsResponse(
    val success: Boolean,
    val comments: List<Comment>
)

data class CreateCommentRequest(
    val text: String,
    val author: String = "Anonymous"
)

data class CommentResponse(
    val success: Boolean,
    val comment: Comment
)

data class DeleteResponse(
    val success: Boolean,
    val message: String
)

