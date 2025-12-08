package com.digirakshak.app.api;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J(\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\bH\u00a7@\u00a2\u0006\u0002\u0010\tJ\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00032\b\b\u0001\u0010\f\u001a\u00020\rH\u00a7@\u00a2\u0006\u0002\u0010\u000eJF\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00032\b\b\u0001\u0010\u0010\u001a\u00020\u00112\b\b\u0001\u0010\u0012\u001a\u00020\u00112\b\b\u0001\u0010\u0013\u001a\u00020\u00112\b\b\u0001\u0010\u0014\u001a\u00020\u00112\b\b\u0001\u0010\u0015\u001a\u00020\u0016H\u00a7@\u00a2\u0006\u0002\u0010\u0017J\u001e\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u00032\b\b\u0001\u0010\u001a\u001a\u00020\u0006H\u00a7@\u00a2\u0006\u0002\u0010\u001bJ\u001e\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H\u00a7@\u00a2\u0006\u0002\u0010\u001bJ(\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00032\b\b\u0003\u0010 \u001a\u00020!2\b\b\u0003\u0010\"\u001a\u00020!H\u00a7@\u00a2\u0006\u0002\u0010#J(\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010&\u001a\u00020\'H\u00a7@\u00a2\u0006\u0002\u0010(\u00a8\u0006)"}, d2 = {"Lcom/digirakshak/app/api/CommunityService;", "", "addComment", "Lretrofit2/Response;", "Lcom/digirakshak/app/api/CommentResponse;", "postId", "", "comment", "Lcom/digirakshak/app/api/CreateCommentRequest;", "(Ljava/lang/String;Lcom/digirakshak/app/api/CreateCommentRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createPost", "Lcom/digirakshak/app/api/CommunityPostResponse;", "post", "Lcom/digirakshak/app/api/CreatePostRequest;", "(Lcom/digirakshak/app/api/CreatePostRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createPostWithImage", "title", "Lokhttp3/RequestBody;", "content", "category", "author", "image", "Lokhttp3/MultipartBody$Part;", "(Lokhttp3/RequestBody;Lokhttp3/RequestBody;Lokhttp3/RequestBody;Lokhttp3/RequestBody;Lokhttp3/MultipartBody$Part;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteComment", "Lcom/digirakshak/app/api/DeleteResponse;", "commentId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getComments", "Lcom/digirakshak/app/api/CommentsResponse;", "getPosts", "Lcom/digirakshak/app/api/CommunityPostsResponse;", "page", "", "limit", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "likePost", "Lcom/digirakshak/app/api/LikeResponse;", "request", "Lcom/digirakshak/app/api/LikeRequest;", "(Ljava/lang/String;Lcom/digirakshak/app/api/LikeRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface CommunityService {
    
    @retrofit2.http.GET(value = "api/community/posts")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getPosts(@retrofit2.http.Query(value = "page")
    int page, @retrofit2.http.Query(value = "limit")
    int limit, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.digirakshak.app.api.CommunityPostsResponse>> $completion);
    
    @retrofit2.http.POST(value = "api/community/posts")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object createPost(@retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.digirakshak.app.api.CreatePostRequest post, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.digirakshak.app.api.CommunityPostResponse>> $completion);
    
    @retrofit2.http.Multipart()
    @retrofit2.http.POST(value = "api/community/posts/upload")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object createPostWithImage(@retrofit2.http.Part(value = "title")
    @org.jetbrains.annotations.NotNull()
    okhttp3.RequestBody title, @retrofit2.http.Part(value = "content")
    @org.jetbrains.annotations.NotNull()
    okhttp3.RequestBody content, @retrofit2.http.Part(value = "category")
    @org.jetbrains.annotations.NotNull()
    okhttp3.RequestBody category, @retrofit2.http.Part(value = "author")
    @org.jetbrains.annotations.NotNull()
    okhttp3.RequestBody author, @retrofit2.http.Part()
    @org.jetbrains.annotations.NotNull()
    okhttp3.MultipartBody.Part image, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.digirakshak.app.api.CommunityPostResponse>> $completion);
    
    @retrofit2.http.POST(value = "api/community/posts/{postId}/like")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object likePost(@retrofit2.http.Path(value = "postId")
    @org.jetbrains.annotations.NotNull()
    java.lang.String postId, @retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.digirakshak.app.api.LikeRequest request, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.digirakshak.app.api.LikeResponse>> $completion);
    
    @retrofit2.http.GET(value = "api/community/posts/{postId}/comments")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object getComments(@retrofit2.http.Path(value = "postId")
    @org.jetbrains.annotations.NotNull()
    java.lang.String postId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.digirakshak.app.api.CommentsResponse>> $completion);
    
    @retrofit2.http.POST(value = "api/community/posts/{postId}/comments")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object addComment(@retrofit2.http.Path(value = "postId")
    @org.jetbrains.annotations.NotNull()
    java.lang.String postId, @retrofit2.http.Body()
    @org.jetbrains.annotations.NotNull()
    com.digirakshak.app.api.CreateCommentRequest comment, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.digirakshak.app.api.CommentResponse>> $completion);
    
    @retrofit2.http.DELETE(value = "api/community/comments/{commentId}")
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteComment(@retrofit2.http.Path(value = "commentId")
    @org.jetbrains.annotations.NotNull()
    java.lang.String commentId, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.digirakshak.app.api.DeleteResponse>> $completion);
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 3, xi = 48)
    public static final class DefaultImpls {
    }
}