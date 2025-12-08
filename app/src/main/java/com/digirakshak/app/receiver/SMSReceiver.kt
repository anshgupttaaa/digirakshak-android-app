package com.digirakshak.app.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.provider.Telephony
import android.telephony.SmsMessage
import com.digirakshak.app.service.SMSScanService

class SMSReceiver : BroadcastReceiver() {
    
    override fun onReceive(context: Context, intent: Intent) {
        if (Telephony.Sms.Intents.SMS_RECEIVED_ACTION == intent.action) {
            val messages = Telephony.Sms.Intents.getMessagesFromIntent(intent)
            
            messages.forEach { smsMessage ->
                val sender = smsMessage.originatingAddress ?: "Unknown"
                val body = smsMessage.messageBody ?: ""
                
                // Start scan service
                val scanIntent = Intent(context, SMSScanService::class.java).apply {
                    putExtra("sender", sender)
                    putExtra("body", body)
                }
                context.startService(scanIntent)
            }
        }
    }
}

