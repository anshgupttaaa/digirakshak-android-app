package com.digirakshak.app.model

data class CommunityPost(
    val id: String,
    val title: String,
    val content: String,
    val author: String,
    val upvotes: Int = 0,
    val category: String,
    val timestamp: Long,
    val imageUrl: String? = null,
    val commentCount: Int = 0
) {
    fun getTimeAgo(): String {
        val diff = System.currentTimeMillis() - timestamp
        val seconds = diff / 1000
        val minutes = seconds / 60
        val hours = minutes / 60
        val days = hours / 24
        
        return when {
            days > 0 -> "$days day${if (days > 1) "s" else ""} ago"
            hours > 0 -> "$hours hour${if (hours > 1) "s" else ""} ago"
            minutes > 0 -> "$minutes minute${if (minutes > 1) "s" else ""} ago"
            else -> "Just now"
        }
    }
}

