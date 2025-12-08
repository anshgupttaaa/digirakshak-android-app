package com.digirakshak.app.model

data class ChatMessage(
    val text: String,
    val isUser: Boolean,
    val timestamp: Long
)

