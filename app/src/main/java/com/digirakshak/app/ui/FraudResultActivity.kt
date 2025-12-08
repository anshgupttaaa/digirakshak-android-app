package com.digirakshak.app.ui

import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.digirakshak.app.R
import com.digirakshak.app.databinding.ActivityFraudResultBinding
import com.digirakshak.app.utils.FraudDetection

class FraudResultActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityFraudResultBinding
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFraudResultBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        val score = intent.getIntExtra("score", 0)
        val riskLevel = intent.getSerializableExtra("riskLevel") as? FraudDetection.RiskLevel
        val reasons = intent.getStringArrayListExtra("reasons") ?: arrayListOf()
        val sender = intent.getStringExtra("sender") ?: "Unknown"
        val body = intent.getStringExtra("body") ?: ""
        
        // Update analytics
        updateAnalytics(score, riskLevel, reasons)
        
        displayResult(score, riskLevel, reasons, sender, body)
        
        binding.btnClose.setOnClickListener {
            finish()
        }
        
        binding.btnReport.setOnClickListener {
            // TODO: Open report dialog
            Toast.makeText(this, "Report feature coming soon", Toast.LENGTH_SHORT).show()
        }
    }
    
    private fun displayResult(
        score: Int,
        riskLevel: FraudDetection.RiskLevel?,
        reasons: List<String>,
        sender: String,
        body: String
    ) {
        binding.textViewSender.text = "From: $sender"
        binding.textViewBody.text = body
        binding.textViewScore.text = "$score%"
        
        val (riskText, riskColor) = when (riskLevel) {
            FraudDetection.RiskLevel.CRITICAL -> Pair("Critical Danger", R.color.risk_critical)
            FraudDetection.RiskLevel.HIGH -> Pair("High Risk", R.color.risk_high)
            FraudDetection.RiskLevel.SUSPICIOUS -> Pair("Suspicious", R.color.risk_suspicious)
            FraudDetection.RiskLevel.CAREFUL -> Pair("Be Careful", R.color.risk_careful)
            FraudDetection.RiskLevel.SAFE -> Pair("Safe", R.color.risk_safe)
            null -> Pair("Unknown", R.color.text_secondary_light)
        }
        
        binding.textViewRiskLevel.text = riskText
        binding.textViewRiskLevel.setTextColor(
            ContextCompat.getColor(this, riskColor)
        )
        
        // Display reasons
        if (reasons.isNotEmpty()) {
            binding.textViewReasons.text = reasons.joinToString("\n• ", "• ")
        } else {
            binding.textViewReasons.text = "No specific patterns detected"
        }
        
        // Set card background color based on risk
        binding.cardResult.setCardBackgroundColor(
            ContextCompat.getColor(this, riskColor)
        )
    }
    
    private fun updateAnalytics(score: Int, riskLevel: FraudDetection.RiskLevel?, reasons: List<String>) {
        val prefs = getSharedPreferences("DigiRakshakPrefs", MODE_PRIVATE)
        
        // Update fraud/safe counts
        when (riskLevel) {
            FraudDetection.RiskLevel.CRITICAL, 
            FraudDetection.RiskLevel.HIGH, 
            FraudDetection.RiskLevel.SUSPICIOUS -> {
                val fraudCount = prefs.getInt("fraud_detected", 0) + 1
                prefs.edit().putInt("fraud_detected", fraudCount).apply()
                
                // Update top scam type from reasons
                if (reasons.isNotEmpty()) {
                    val topScam = reasons.firstOrNull()?.substringBefore(":") ?: "Unknown"
                    prefs.edit().putString("top_scam_type", topScam).apply()
                }
            }
            FraudDetection.RiskLevel.SAFE, 
            FraudDetection.RiskLevel.CAREFUL -> {
                val safeCount = prefs.getInt("safe_messages", 0) + 1
                prefs.edit().putInt("safe_messages", safeCount).apply()
            }
            null -> {}
        }
    }
}

