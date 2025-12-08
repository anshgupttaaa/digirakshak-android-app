package com.digirakshak.app.ui

import android.content.SharedPreferences
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.digirakshak.app.R
import com.digirakshak.app.databinding.ActivityAnalyticsBinding

class AnalyticsActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityAnalyticsBinding
    private lateinit var prefs: SharedPreferences
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAnalyticsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        prefs = getSharedPreferences("DigiRakshakPrefs", MODE_PRIVATE)
        
        // Back button
        binding.btnBack.setOnClickListener {
            finish()
        }
        
        loadStatistics()
    }
    
    private fun loadStatistics() {
        // Load from SharedPreferences - starts empty, updates as user scans
        val totalScans = prefs.getInt("total_scans", 0)
        val fraudDetected = prefs.getInt("fraud_detected", 0)
        val safeMessages = prefs.getInt("safe_messages", 0)
        
        binding.textViewTotalScans.text = totalScans.toString()
        binding.textViewFraudDetected.text = fraudDetected.toString()
        binding.textViewSafeMessages.text = safeMessages.toString()
        
        // Calculate detection rate
        val detectionRate = if (totalScans > 0) {
            ((fraudDetected.toFloat() / totalScans.toFloat()) * 100).toInt()
        } else {
            0
        }
        binding.textViewDetectionRate.text = "$detectionRate%"
        
        // Update risk distribution (simplified - can be enhanced)
        val highRisk = prefs.getInt("high_risk_count", 0)
        val mediumRisk = prefs.getInt("medium_risk_count", 0)
        
        binding.textViewHighRisk.text = highRisk.toString()
        binding.textViewMediumRisk.text = mediumRisk.toString()
        
        // Update progress bars (percentage of total)
        val maxRisk = maxOf(highRisk, mediumRisk, 1)
        binding.progressHighRisk.progress = if (maxRisk > 0) (highRisk * 100 / maxRisk) else 0
        binding.progressMediumRisk.progress = if (maxRisk > 0) (mediumRisk * 100 / maxRisk) else 0
    }
}

