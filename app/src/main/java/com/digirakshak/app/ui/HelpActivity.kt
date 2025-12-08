package com.digirakshak.app.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.digirakshak.app.databinding.ActivityHelpBinding

class HelpActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityHelpBinding
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHelpBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Help & Support"
        
        binding.textViewHelpContent.text = """
            How to Use DigiRakshak
            
            1. Scan SMS Messages
            - Tap "Scan SMS" to view all your messages
            - Select any message to analyze for fraud
            - The app will show risk level and detected patterns
            
            2. Take Photo
            - Use camera to capture SMS screenshot
            - OCR will extract text automatically
            - Fraud analysis runs automatically
            
            3. Upload Image
            - Select image from gallery
            - Text is extracted and analyzed
            
            4. Paste Clipboard
            - Copy any text to clipboard
            - Tap "Paste from Clipboard"
            - Instant fraud analysis
            
            5. Community
            - Share fraud warnings with others
            - View community posts about scams
            - Like and comment on posts
            
            6. Emergency Contacts
            - One-tap dialing to helplines
            - Cyber Crime Helpline: 1930
            - Police Emergency: 100
            
            7. AI Assistant
            - Ask questions about fraud
            - Get instant answers
            - Learn about scam patterns
            
            Understanding Risk Levels
            
            Critical Danger (80-100%): Delete immediately, report to 1930
            High Risk (60-79%): Very likely scam, don't respond
            Suspicious (40-59%): Verify with official sources
            Be Careful (20-39%): Some warning signs, be cautious
            Safe (0-19%): Appears legitimate
            
            Privacy & Security
            
            - All analysis happens on your device
            - No SMS content is uploaded to servers
            - Your data stays private
            - Offline fraud detection works without internet
            
            Need More Help?
            
            Contact us at: support@digirakshak.com
        """.trimIndent()
    }
    
    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}

