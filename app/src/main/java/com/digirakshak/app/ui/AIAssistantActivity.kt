package com.digirakshak.app.ui

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.digirakshak.app.R
import com.digirakshak.app.adapter.ChatAdapter
import com.digirakshak.app.databinding.ActivityAiAssistantBinding
import com.digirakshak.app.model.ChatMessage
import com.digirakshak.app.utils.LocalTranslations

class AIAssistantActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityAiAssistantBinding
    private lateinit var chatAdapter: ChatAdapter
    private val chatMessages = mutableListOf<ChatMessage>()
    private lateinit var translations: LocalTranslations
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAiAssistantBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        translations = LocalTranslations(this)
        
        setupRecyclerView()
        setupClickListeners()
        showWelcomeMessage()
    }
    
    private fun setupRecyclerView() {
        chatAdapter = ChatAdapter(chatMessages)
        binding.recyclerViewChat.apply {
            layoutManager = LinearLayoutManager(this@AIAssistantActivity)
            adapter = chatAdapter
        }
    }
    
    private fun setupClickListeners() {
        val sendMessage = {
            val message = binding.editTextMessage.text.toString().trim()
            if (message.isNotEmpty()) {
                addUserMessage(message)
                binding.editTextMessage.setText("")
                generateAIResponse(message)
            }
        }
        
        binding.btnSend.setOnClickListener {
            sendMessage()
        }
        
        // Handle Enter key
        binding.editTextMessage.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == android.view.inputmethod.EditorInfo.IME_ACTION_SEND) {
                sendMessage()
                true
            } else {
                false
            }
        }
        
        // Example questions
        binding.btnExample1.setOnClickListener {
            binding.editTextMessage.setText("How do I identify a fraud SMS?")
            sendMessage()
        }
        
        binding.btnExample2.setOnClickListener {
            binding.editTextMessage.setText("What should I do if I receive a suspicious message?")
            sendMessage()
        }
    }
    
    private fun showWelcomeMessage() {
        val welcomeMessage = ChatMessage(
            text = "Hello! I'm your AI fraud detection assistant. Ask me anything about SMS fraud, scams, or how to stay safe.",
            isUser = false,
            timestamp = System.currentTimeMillis()
        )
        chatMessages.add(welcomeMessage)
        chatAdapter.notifyItemInserted(chatMessages.size - 1)
        binding.recyclerViewChat.scrollToPosition(chatMessages.size - 1)
    }
    
    private fun addUserMessage(text: String) {
        val message = ChatMessage(
            text = text,
            isUser = true,
            timestamp = System.currentTimeMillis()
        )
        chatMessages.add(message)
        chatAdapter.notifyItemInserted(chatMessages.size - 1)
        binding.recyclerViewChat.scrollToPosition(chatMessages.size - 1)
    }
    
    private fun generateAIResponse(userMessage: String) {
        binding.progressBar.visibility = View.VISIBLE
        
        // Simulate AI thinking
        android.os.Handler(android.os.Looper.getMainLooper()).postDelayed({
            val response = getAIResponse(userMessage)
            val aiMessage = ChatMessage(
                text = response,
                isUser = false,
                timestamp = System.currentTimeMillis()
            )
            chatMessages.add(aiMessage)
            chatAdapter.notifyItemInserted(chatMessages.size - 1)
            binding.recyclerViewChat.scrollToPosition(chatMessages.size - 1)
            binding.progressBar.visibility = View.GONE
        }, 1000)
    }
    
    private fun getAIResponse(userMessage: String): String {
        val lowerMessage = userMessage.lowercase()
        
        return when {
            lowerMessage.contains("identify") || lowerMessage.contains("fraud") -> {
                "To identify fraud SMS, look for:\n\n" +
                "• Requests for OTP, PIN, or passwords\n" +
                "• Urgent threats (account blocked, KYC expired)\n" +
                "• Prize/lottery claims you didn't enter\n" +
                "• Suspicious links (bit.ly, tinyurl)\n" +
                "• Requests to install apps (AnyDesk, TeamViewer)\n" +
                "• Money transfer requests\n\n" +
                "If you see these, it's likely a scam!"
            }
            lowerMessage.contains("suspicious") || lowerMessage.contains("receive") -> {
                "If you receive a suspicious SMS:\n\n" +
                "1. DO NOT click any links\n" +
                "2. DO NOT share OTP, PIN, or passwords\n" +
                "3. DO NOT call the number provided\n" +
                "4. Scan the message in DigiRakshak\n" +
                "5. Report to Cyber Crime Helpline: 1930\n" +
                "6. Block the sender\n\n" +
                "Stay safe!"
            }
            lowerMessage.contains("bank") || lowerMessage.contains("link") -> {
                "Bank SMS Safety:\n\n" +
                "• Real banks NEVER ask for OTP via SMS\n" +
                "• Real banks NEVER ask you to click links\n" +
                "• Real banks NEVER threaten to block accounts\n" +
                "• Always verify by calling bank's official number\n" +
                "• Check sender ID (should be bank's official ID)\n\n" +
                "When in doubt, contact your bank directly!"
            }
            lowerMessage.contains("otp") -> {
                "OTP Fraud Prevention:\n\n" +
                "• NEVER share OTP with anyone\n" +
                "• OTP is only for you\n" +
                "• Banks/companies will NEVER ask for OTP\n" +
                "• If someone asks for OTP, it's 100% a scam\n" +
                "• OTP expires in 2-5 minutes\n\n" +
                "Remember: OTP = One Time Password (only for you!)"
            }
            else -> {
                "I'm here to help you stay safe from SMS fraud!\n\n" +
                "You can ask me about:\n" +
                "• How to identify fraud SMS\n" +
                "• What to do if you receive suspicious messages\n" +
                "• Bank SMS safety\n" +
                "• OTP fraud prevention\n" +
                "• Common scam types\n\n" +
                "Feel free to ask anything!"
            }
        }
    }
}

