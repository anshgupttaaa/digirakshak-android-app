package com.digirakshak.app.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import com.digirakshak.app.R
import com.digirakshak.app.databinding.ActivitySettingsBinding
import com.digirakshak.app.utils.LanguageManager
import com.digirakshak.app.utils.LocalTranslations

class SettingsActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivitySettingsBinding
    private lateinit var languageManager: LanguageManager
    private lateinit var translations: LocalTranslations
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySettingsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        languageManager = LanguageManager(this)
        translations = LocalTranslations(this)
        
        setupUI()
        setupClickListeners()
    }
    
    private fun setupUI() {
        binding.textViewCurrentLanguage.text = "Current: ${languageManager.getCurrentLanguage().displayName}"
        
        // Check dark mode from preferences
        val prefs = getSharedPreferences("DigiRakshakPrefs", MODE_PRIVATE)
        val isDarkMode = prefs.getBoolean("dark_mode", false)
        binding.switchDarkMode.isChecked = isDarkMode
        
        // Apply current theme
        if (isDarkMode) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        }
    }
    
    private fun setupClickListeners() {
        binding.btnChangeLanguage.setOnClickListener {
            val intent = Intent(this, LanguageOnboardingActivity::class.java)
            startActivity(intent)
        }
        
        binding.switchDarkMode.setOnCheckedChangeListener { _, isChecked ->
            val prefs = getSharedPreferences("DigiRakshakPrefs", MODE_PRIVATE)
            prefs.edit().putBoolean("dark_mode", isChecked).apply()
            
            if (isChecked) {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES)
            } else {
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
            }
        }
        
        binding.btnClearHistory.setOnClickListener {
            val prefs = getSharedPreferences("DigiRakshakPrefs", MODE_PRIVATE)
            prefs.edit()
                .putInt("total_scans", 0)
                .putInt("fraud_detected", 0)
                .putInt("safe_messages", 0)
                .putString("top_scam_type", "None")
                .apply()
            android.widget.Toast.makeText(this, "History cleared", android.widget.Toast.LENGTH_SHORT).show()
        }
        
        binding.btnHelp.setOnClickListener {
            val intent = Intent(this, HelpActivity::class.java)
            startActivity(intent)
        }
        
        binding.btnAbout.setOnClickListener {
            android.widget.Toast.makeText(this, "DigiRakshak v1.0.0\nProtecting users from fraud", android.widget.Toast.LENGTH_LONG).show()
        }
    }
}

