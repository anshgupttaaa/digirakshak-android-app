package com.digirakshak.app.ui

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.digirakshak.app.R
import com.digirakshak.app.databinding.ActivityEmergencyContactsBinding

class EmergencyContactsActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityEmergencyContactsBinding
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEmergencyContactsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        setupClickListeners()
    }
    
    private fun setupClickListeners() {
        binding.btnCyberCrime.setOnClickListener {
            callNumber("1930")
        }
        
        binding.btnPolice.setOnClickListener {
            callNumber("100")
        }
        
        binding.btnWomenHelpline.setOnClickListener {
            callNumber("181")
        }
        
        binding.btnChildHelpline.setOnClickListener {
            callNumber("1098")
        }
        
        binding.btnReportOnline.setOnClickListener {
            openUrl("https://cybercrime.gov.in")
        }
    }
    
    private fun callNumber(phoneNumber: String) {
        val intent = Intent(Intent.ACTION_DIAL).apply {
            data = Uri.parse("tel:$phoneNumber")
        }
        startActivity(intent)
    }
    
    private fun openUrl(url: String) {
        val intent = Intent(Intent.ACTION_VIEW).apply {
            data = Uri.parse(url)
        }
        startActivity(intent)
    }
}

