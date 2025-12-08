package com.digirakshak.app.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.digirakshak.app.R
import com.digirakshak.app.databinding.ActivityDashboardBinding
import com.digirakshak.app.utils.LanguageManager
import com.digirakshak.app.utils.LocalTranslations

class DashboardActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityDashboardBinding
    private lateinit var languageManager: LanguageManager
    private lateinit var translations: LocalTranslations
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        languageManager = LanguageManager(this)
        translations = LocalTranslations(this)
        
        setupUI()
        setupClickListeners()
    }
    
    private fun setupUI() {
        val greeting = "${translations.getString("greeting")}, ${languageManager.getCurrentLanguage().name}"
        binding.textViewGreeting.text = greeting
        binding.textViewAppName.text = translations.getString("app_name")
        binding.textViewTagline.text = translations.getString("app_tagline")
        
        binding.btnQuickScan.text = translations.getString("scanner")
        binding.btnAIAssistant.text = translations.getString("ai_assistant")
        binding.btnViewStats.text = translations.getString("analytics")
    }
    
    private fun setupClickListeners() {
        binding.btnQuickScan.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
        }
        
        binding.btnAIAssistant.setOnClickListener {
            startActivity(Intent(this, AIAssistantActivity::class.java))
        }
        
        binding.btnViewStats.setOnClickListener {
            startActivity(Intent(this, AnalyticsActivity::class.java))
        }
    }
}

