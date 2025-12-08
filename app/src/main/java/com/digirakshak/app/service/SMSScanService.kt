package com.digirakshak.app.service

import android.app.Service
import android.content.Intent
import android.os.IBinder
import android.widget.Toast
import com.digirakshak.app.utils.FraudDetection
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class SMSScanService : Service() {
    
    private val fraudDetection = FraudDetection(this)
    
    override fun onBind(intent: Intent?): IBinder? = null
    
    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val sender = intent?.getStringExtra("sender") ?: return START_NOT_STICKY
        val body = intent.getStringExtra("body") ?: return START_NOT_STICKY
        
        CoroutineScope(Dispatchers.IO).launch {
            val result = fraudDetection.analyzeSMS(sender, body)
            
            if (result.riskLevel == FraudDetection.RiskLevel.CRITICAL ||
                result.riskLevel == FraudDetection.RiskLevel.HIGH) {
                
                // Show notification
                showFraudAlert(sender, body, result)
            }
        }
        
        return START_NOT_STICKY
    }
    
    private fun showFraudAlert(
        sender: String,
        body: String,
        result: FraudDetection.FraudResult
    ) {
        // TODO: Create notification
        Toast.makeText(
            this,
            "Fraud Alert: ${result.riskLevel} - ${result.reasons.firstOrNull()}",
            Toast.LENGTH_LONG
        ).show()
    }
}

