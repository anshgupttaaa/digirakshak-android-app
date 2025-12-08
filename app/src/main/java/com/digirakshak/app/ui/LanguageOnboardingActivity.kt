package com.digirakshak.app.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.digirakshak.app.R
import com.digirakshak.app.adapter.LanguageAdapter
import com.digirakshak.app.databinding.ActivityLanguageOnboardingBinding
import com.digirakshak.app.utils.LanguageManager

class LanguageOnboardingActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityLanguageOnboardingBinding
    private lateinit var languageManager: LanguageManager
    private lateinit var languageAdapter: LanguageAdapter
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLanguageOnboardingBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        languageManager = LanguageManager(this)
        
        setupRecyclerView()
        setupButton()
    }
    
    private fun setupRecyclerView() {
        val languages = LanguageManager.Language.values().toList()
        languageAdapter = LanguageAdapter(languages) { language ->
            languageManager.setLanguage(language)
            // Update selected language
            (binding.recyclerViewLanguages.adapter as? LanguageAdapter)?.let {
                it.notifyDataSetChanged()
            }
        }
        
        binding.recyclerViewLanguages.apply {
            layoutManager = GridLayoutManager(this@LanguageOnboardingActivity, 2)
            adapter = languageAdapter
        }
    }
    
    private fun setupButton() {
        binding.btnContinue.setOnClickListener {
            val selectedLang = languageManager.getCurrentLanguage()
            if (selectedLang != null) {
                getSharedPreferences("DigiRakshakPrefs", MODE_PRIVATE)
                    .edit()
                    .putBoolean("language_selected", true)
                    .apply()
                val intent = Intent(this, DashboardActivity::class.java)
                startActivity(intent)
                finish()
            } else {
                Toast.makeText(this, "Please select a language", Toast.LENGTH_SHORT).show()
            }
        }
    }
}

