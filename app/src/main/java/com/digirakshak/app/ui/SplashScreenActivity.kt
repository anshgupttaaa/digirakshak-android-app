package com.digirakshak.app.ui

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.digirakshak.app.R
import com.digirakshak.app.databinding.ActivitySplashScreenBinding

class SplashScreenActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivitySplashScreenBinding
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        // Animate progress bar
        animateProgressBar()
        
        // Navigate after delay
        Handler(Looper.getMainLooper()).postDelayed({
            val prefs = getSharedPreferences("DigiRakshakPrefs", MODE_PRIVATE)
            val languageSelected = prefs.getBoolean("language_selected", false)
            
            val intent = if (languageSelected) {
                Intent(this, DashboardActivity::class.java)
            } else {
                Intent(this, LanguageOnboardingActivity::class.java)
            }
            startActivity(intent)
            finish()
        }, 3000) // 3 seconds
    }
    
    private fun animateProgressBar() {
        binding.progressBar.progress = 0
        Thread {
            for (i in 0..100) {
                Thread.sleep(30)
                runOnUiThread {
                    binding.progressBar.progress = i
                }
            }
        }.start()
    }
}

