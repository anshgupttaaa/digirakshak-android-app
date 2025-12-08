package com.digirakshak.app.model

import java.util.Date

data class SMSMessage(
    val id: String,
    val sender: String,
    val body: String,
    val date: Long,
    val address: String? = null
) {
    fun getFormattedDate(): String {
        return android.text.format.DateFormat.format("dd/MM/yyyy HH:mm", Date(date)).toString()
    }
}

