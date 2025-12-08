package com.digirakshak.app.ui

import android.Manifest
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.provider.Telephony
import android.view.MenuItem
import android.view.View
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.digirakshak.app.R
import com.digirakshak.app.adapter.SMSListAdapter
import com.digirakshak.app.databinding.ActivityMainBinding
import com.digirakshak.app.model.SMSMessage
import com.digirakshak.app.ui.CameraActivity
import com.digirakshak.app.ui.FraudResultActivity
import com.digirakshak.app.utils.FraudDetection
import com.digirakshak.app.utils.LanguageManager
import com.digirakshak.app.viewmodel.MainViewModel
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: MainViewModel
    private lateinit var smsAdapter: SMSListAdapter
    private lateinit var fraudDetection: FraudDetection
    private lateinit var languageManager: LanguageManager
    
    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val smsGranted = permissions[Manifest.permission.READ_SMS] ?: false
        if (smsGranted) {
            loadSMSMessages()
        } else {
            showPermissionDialog()
        }
    }
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        // Check if language is selected
        languageManager = LanguageManager(this)
        if (languageManager.getCurrentLanguage() == null || 
            !getSharedPreferences("DigiRakshakPrefs", Context.MODE_PRIVATE)
                .getBoolean("language_selected", false)) {
            startActivity(Intent(this, LanguageOnboardingActivity::class.java))
            finish()
            return
        }
        
        // Initialize components
        fraudDetection = FraudDetection(this)
        viewModel = ViewModelProvider(this)[MainViewModel::class.java]
        
        setupUI()
        setupBottomNavigation()
        checkPermissions()
        observeViewModel()
    }
    
    private fun setupUI() {
        // Set up RecyclerView
        smsAdapter = SMSListAdapter { sms ->
            scanSMS(sms)
        }
        binding.recyclerViewSMS.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = smsAdapter
        }
        
        // Set up action buttons
        binding.btnTakePhoto.setOnClickListener {
            openCamera()
        }
        
        binding.btnUploadImage.setOnClickListener {
            openImagePicker()
        }
        
        binding.btnPasteClipboard.setOnClickListener {
            pasteFromClipboard()
        }
        
        binding.btnScanManual.setOnClickListener {
            scanManualInput()
        }
        
        binding.btnListenNotification.setOnClickListener {
            // Listen to notification functionality
            Toast.makeText(this, "Listen to Notification feature coming soon", Toast.LENGTH_SHORT).show()
        }
        
        // Auto-load SMS if permission is granted
        if (checkSMSPermission()) {
            loadSMSMessages()
        }
    }
    
    private fun setupBottomNavigation() {
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    startActivity(Intent(this, DashboardActivity::class.java))
                    true
                }
                R.id.nav_scanner -> {
                    // Already on scanner
                    true
                }
                R.id.nav_community -> {
                    startActivity(Intent(this, CommunityActivity::class.java))
                    true
                }
                R.id.nav_emergency -> {
                    startActivity(Intent(this, EmergencyContactsActivity::class.java))
                    true
                }
                R.id.nav_settings -> {
                    startActivity(Intent(this, SettingsActivity::class.java))
                    true
                }
                else -> false
            }
        }
        binding.bottomNavigation.selectedItemId = R.id.nav_scanner
    }
    
    private fun checkPermissions() {
        if (checkSMSPermission()) {
            // Auto-load SMS if permission granted
        }
    }
    
    private fun checkSMSPermission(): Boolean {
        return ContextCompat.checkSelfPermission(
            this,
            Manifest.permission.READ_SMS
        ) == PackageManager.PERMISSION_GRANTED
    }
    
    private fun requestSMSPermission() {
        requestPermissionLauncher.launch(
            arrayOf(
                Manifest.permission.READ_SMS,
                Manifest.permission.RECEIVE_SMS
            )
        )
    }
    
    private fun showPermissionDialog() {
        MaterialAlertDialogBuilder(this)
            .setTitle(getString(R.string.permission_sms_required))
            .setMessage("DigiRakshak needs SMS permission to scan your messages for fraud detection.")
            .setPositiveButton(getString(R.string.grant_permission)) { _, _ ->
                requestSMSPermission()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }
    
    private fun loadSMSMessages() {
        binding.progressBar.visibility = View.VISIBLE
        viewModel.loadSMSMessages(this)
    }
    
    private fun observeViewModel() {
        viewModel.smsList.observe(this) { smsList ->
            binding.progressBar.visibility = View.GONE
            if (smsList.isEmpty()) {
                binding.textViewEmpty.visibility = View.VISIBLE
                binding.recyclerViewSMS.visibility = View.GONE
            } else {
                binding.textViewEmpty.visibility = View.GONE
                binding.recyclerViewSMS.visibility = View.VISIBLE
                smsAdapter.submitList(smsList)
            }
        }
        
        viewModel.error.observe(this) { error ->
            binding.progressBar.visibility = View.GONE
            Toast.makeText(this, error, Toast.LENGTH_SHORT).show()
        }
    }
    
    private fun scanSMS(sms: SMSMessage) {
        binding.progressBar.visibility = View.VISIBLE
        
        Thread {
            val result = fraudDetection.analyzeSMS(sms.sender, sms.body)
            
            runOnUiThread {
                binding.progressBar.visibility = View.GONE
                showFraudResult(sms, result)
            }
        }.start()
    }
    
    private fun showFraudResult(sms: SMSMessage, result: FraudDetection.FraudResult) {
        val intent = Intent(this, FraudResultActivity::class.java).apply {
            putExtra("score", result.score)
            putExtra("riskLevel", result.riskLevel)
            putExtra("reasons", ArrayList(result.reasons))
            putExtra("sender", sms.sender)
            putExtra("body", sms.body)
        }
        startActivity(intent)
    }
    
    private val cameraLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val extractedText = result.data?.getStringExtra("extracted_text")
            if (!extractedText.isNullOrEmpty()) {
                analyzeText(extractedText, "Camera")
            }
        }
    }
    
    private val imagePickerLauncher = registerForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri ->
        if (uri != null) {
            processImage(uri)
        }
    }
    
    private fun openCamera() {
        val intent = Intent(this, CameraActivity::class.java)
        cameraLauncher.launch(intent)
    }
    
    private fun openImagePicker() {
        imagePickerLauncher.launch("image/*")
    }
    
    private fun processImage(uri: android.net.Uri) {
        binding.progressBar.visibility = View.VISIBLE
        
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val inputStream = contentResolver.openInputStream(uri)
                val bitmap = android.graphics.BitmapFactory.decodeStream(inputStream)
                inputStream?.close()
                
                val ocrScanner = com.digirakshak.app.utils.OCRScanner()
                val inputImage = com.google.mlkit.vision.common.InputImage.fromBitmap(bitmap, 0)
                val extractedText = ocrScanner.extractTextFromImage(inputImage, useHindi = true)
                
                withContext(Dispatchers.Main) {
                    binding.progressBar.visibility = View.GONE
                    if (extractedText.isNotEmpty()) {
                        analyzeText(extractedText, "Image Upload")
                    } else {
                        Toast.makeText(this@MainActivity, "No text found in image", Toast.LENGTH_SHORT).show()
                    }
                }
            } catch (e: Exception) {
                runOnUiThread {
                    binding.progressBar.visibility = View.GONE
                    Toast.makeText(this@MainActivity, "Failed to process image: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }.start()
    }
    
    private fun scanManualInput() {
        val messageText = binding.editTextMessage.text.toString().trim()
        val senderText = binding.editTextSender.text.toString().trim()
        
        if (messageText.isEmpty()) {
            Toast.makeText(this, "Please enter an SMS message to scan", Toast.LENGTH_SHORT).show()
            return
        }
        
        val sender = if (senderText.isNotEmpty()) senderText else "Manual Input"
        analyzeText(messageText, sender)
    }
    
    private fun pasteFromClipboard() {
        val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as android.content.ClipboardManager
        val clipData = clipboard.primaryClip
        if (clipData != null && clipData.itemCount > 0) {
            val text = clipData.getItemAt(0).text.toString()
            if (text.isNotEmpty()) {
                // Paste into message field
                binding.editTextMessage.setText(text)
                // Optionally auto-scan
                // analyzeText(text, "Clipboard")
            } else {
                Toast.makeText(this, "Clipboard is empty", Toast.LENGTH_SHORT).show()
            }
        } else {
            Toast.makeText(this, "Clipboard is empty", Toast.LENGTH_SHORT).show()
        }
    }
    
    private fun analyzeText(text: String, source: String) {
        // Update analytics
        val prefs = getSharedPreferences("DigiRakshakPrefs", MODE_PRIVATE)
        val totalScans = prefs.getInt("total_scans", 0) + 1
        prefs.edit().putInt("total_scans", totalScans).apply()
        binding.progressBar.visibility = View.VISIBLE
        
        Thread {
            val result = fraudDetection.analyzeSMS(source, text)
            
            runOnUiThread {
                binding.progressBar.visibility = View.GONE
                showFraudResultDialog(text, source, result)
            }
        }.start()
    }
    
    private fun showFraudResultDialog(
        text: String,
        sender: String,
        result: FraudDetection.FraudResult
    ) {
        // Update analytics based on result
        val prefs = getSharedPreferences("DigiRakshakPrefs", MODE_PRIVATE)
        when (result.riskLevel) {
            FraudDetection.RiskLevel.CRITICAL, 
            FraudDetection.RiskLevel.HIGH, 
            FraudDetection.RiskLevel.SUSPICIOUS -> {
                val fraudCount = prefs.getInt("fraud_detected", 0) + 1
                prefs.edit().putInt("fraud_detected", fraudCount).apply()
                
                // Update top scam type
                if (result.reasons.isNotEmpty()) {
                    val topScam = result.reasons.firstOrNull()?.substringBefore(":") ?: "Unknown"
                    prefs.edit().putString("top_scam_type", topScam).apply()
                }
            }
            FraudDetection.RiskLevel.SAFE, 
            FraudDetection.RiskLevel.CAREFUL -> {
                val safeCount = prefs.getInt("safe_messages", 0) + 1
                prefs.edit().putInt("safe_messages", safeCount).apply()
            }
        }
        
        val intent = Intent(this, FraudResultActivity::class.java).apply {
            putExtra("score", result.score)
            putExtra("riskLevel", result.riskLevel)
            putExtra("reasons", ArrayList(result.reasons))
            putExtra("sender", sender)
            putExtra("body", text)
        }
        startActivity(intent)
    }
}
