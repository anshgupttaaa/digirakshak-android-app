package com.digirakshak.app.ui;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J \u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0007H\u0002J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u000fH\u0002J\b\u0010\u0018\u001a\u00020\u0011H\u0002J\u0010\u0010\u0019\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\rH\u0002J\b\u0010\u001b\u001a\u00020\u0011H\u0002J\b\u0010\u001c\u001a\u00020\u0011H\u0002J\u0012\u0010\u001d\u001a\u00020\u00112\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0014J\b\u0010 \u001a\u00020\u0011H\u0014J\u0010\u0010!\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\rH\u0002J\u0010\u0010\"\u001a\u00020\u00112\u0006\u0010\u001a\u001a\u00020\rH\u0002J\b\u0010#\u001a\u00020\u0011H\u0002J\b\u0010$\u001a\u00020\u0011H\u0002J\b\u0010%\u001a\u00020\u0011H\u0002J\b\u0010&\u001a\u00020\u0011H\u0002J\b\u0010\'\u001a\u00020\u0011H\u0002J,\u0010(\u001a\b\u0012\u0004\u0012\u00020*0)2\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0007H\u0082@\u00a2\u0006\u0002\u0010+R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u00070\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006,"}, d2 = {"Lcom/digirakshak/app/ui/CommunityActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lcom/digirakshak/app/databinding/ActivityCommunityBinding;", "imagePickerLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "", "kotlin.jvm.PlatformType", "postAdapter", "Lcom/digirakshak/app/adapter/CommunityPostAdapter;", "posts", "", "Lcom/digirakshak/app/model/CommunityPost;", "selectedImageUri", "Landroid/net/Uri;", "addPostLocally", "", "title", "content", "category", "getImageFile", "Ljava/io/File;", "uri", "hidePostForm", "likePost", "post", "loadPosts", "loadSamplePosts", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "openComments", "openPostDetails", "setupClickListeners", "setupRecyclerView", "showPostForm", "startAutoRefresh", "submitPost", "uploadPostWithImage", "Lretrofit2/Response;", "Lcom/digirakshak/app/api/CommunityPostResponse;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class CommunityActivity extends androidx.appcompat.app.AppCompatActivity {
    private com.digirakshak.app.databinding.ActivityCommunityBinding binding;
    private com.digirakshak.app.adapter.CommunityPostAdapter postAdapter;
    @org.jetbrains.annotations.NotNull()
    private final java.util.List<com.digirakshak.app.model.CommunityPost> posts = null;
    @org.jetbrains.annotations.Nullable()
    private android.net.Uri selectedImageUri;
    @org.jetbrains.annotations.NotNull()
    private final androidx.activity.result.ActivityResultLauncher<java.lang.String> imagePickerLauncher = null;
    
    public CommunityActivity() {
        super();
    }
    
    @java.lang.Override()
    protected void onCreate(@org.jetbrains.annotations.Nullable()
    android.os.Bundle savedInstanceState) {
    }
    
    private final void setupRecyclerView() {
    }
    
    private final void setupClickListeners() {
    }
    
    private final void showPostForm() {
    }
    
    private final void hidePostForm() {
    }
    
    private final void submitPost() {
    }
    
    private final java.lang.Object uploadPostWithImage(java.lang.String title, java.lang.String content, java.lang.String category, kotlin.coroutines.Continuation<? super retrofit2.Response<com.digirakshak.app.api.CommunityPostResponse>> $completion) {
        return null;
    }
    
    private final java.io.File getImageFile(android.net.Uri uri) {
        return null;
    }
    
    private final void addPostLocally(java.lang.String title, java.lang.String content, java.lang.String category) {
    }
    
    private final void loadPosts() {
    }
    
    private final void loadSamplePosts() {
    }
    
    private final void likePost(com.digirakshak.app.model.CommunityPost post) {
    }
    
    private final void openPostDetails(com.digirakshak.app.model.CommunityPost post) {
    }
    
    private final void openComments(com.digirakshak.app.model.CommunityPost post) {
    }
    
    private final void startAutoRefresh() {
    }
    
    @java.lang.Override()
    protected void onDestroy() {
    }
}