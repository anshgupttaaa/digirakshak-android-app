package com.digirakshak.app.viewmodel

import android.app.Application
import android.database.Cursor
import android.net.Uri
import android.provider.Telephony
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.MutableLiveData
import com.digirakshak.app.model.SMSMessage
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainViewModel(application: Application) : AndroidViewModel(application) {
    
    val smsList = MutableLiveData<List<SMSMessage>>()
    val error = MutableLiveData<String>()
    
    fun loadSMSMessages(context: android.content.Context) {
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val messages = mutableListOf<SMSMessage>()
                val uri = Uri.parse("content://sms/inbox")
                val cursor: Cursor? = context.contentResolver.query(
                    uri,
                    arrayOf("_id", "address", "body", "date"),
                    null,
                    null,
                    "date DESC LIMIT 100"
                )
                
                cursor?.use {
                    val idIndex = it.getColumnIndexOrThrow("_id")
                    val addressIndex = it.getColumnIndexOrThrow("address")
                    val bodyIndex = it.getColumnIndexOrThrow("body")
                    val dateIndex = it.getColumnIndexOrThrow("date")
                    
                    while (it.moveToNext()) {
                        val id = it.getString(idIndex)
                        val address = it.getString(addressIndex)
                        val body = it.getString(bodyIndex)
                        val date = it.getLong(dateIndex)
                        
                        messages.add(
                            SMSMessage(
                                id = id,
                                sender = address,
                                body = body,
                                date = date,
                                address = address
                            )
                        )
                    }
                }
                
                smsList.postValue(messages)
            } catch (e: Exception) {
                error.postValue("Failed to load SMS: ${e.message}")
            }
        }
    }
}

