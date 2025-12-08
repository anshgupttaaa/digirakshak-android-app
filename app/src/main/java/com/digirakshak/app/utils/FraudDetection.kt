package com.digirakshak.app.utils

import android.content.Context
import com.digirakshak.app.R

class FraudDetection(private val context: Context) {
    
    enum class RiskLevel {
        CRITICAL, HIGH, SUSPICIOUS, CAREFUL, SAFE
    }
    
    data class FraudResult(
        val score: Int,
        val riskLevel: RiskLevel,
        val reasons: List<String>
    )
    
    // Legitimate senders whitelist
    private val legitimateSenders = setOf(
        "SBIINB", "HDFCBK", "ICICIB", "AXISBK", "KOTAKB", "PNBSMS",
        "PAYTMB", "PHONEPE", "GPAYB", "BHIMUPI",
        "AMZIND", "FKSHOP", "MYNTRA", "SNAPDL",
        "AIRTEL", "VODAIN", "JIOINF",
        "SWIGGY", "ZOMATO", "UIDAI", "EPFOHO", "IRCTC"
    )
    
    // Fraud patterns with weights
    private val fraudPatterns = listOf(
        // Lottery & Prize Scams (100 points)
        Pattern("you\\s+won|congratulations.*?prize", 100, "Lottery scam"),
        Pattern("kbc.*?winner", 100, "KBC prize scam"),
        Pattern("₹\\s*\\d+\\s*lakh.*?won", 100, "Prize money scam"),
        Pattern("lucky\\s+draw.*?winner", 100, "Lucky draw scam"),
        
        // OTP/Password Phishing (100 points)
        Pattern("share.*?otp", 100, "OTP phishing"),
        Pattern("send.*?(pin|cvv|password)", 100, "Credential request"),
        Pattern("what\\s+is.*?otp", 100, "OTP fishing"),
        
        // Banking/KYC Scams (75 points)
        Pattern("kyc.*?(expire|update|verify)", 75, "KYC scam"),
        Pattern("account.*?block", 75, "Account block scam"),
        Pattern("netbanking.*?suspend", 75, "Netbanking scam"),
        
        // Malicious Links (90 points)
        Pattern("bit\\.ly|tinyurl|goo\\.gl", 90, "Shortened URL phishing"),
        Pattern("click\\.here|tap\\.here", 80, "Urgent link scam"),
        
        // Government Impersonation (90 points)
        Pattern("aadhar.*?(update|block)", 90, "Aadhar scam"),
        Pattern("pan\\s+card.*?expire", 90, "PAN card scam"),
        Pattern("income\\s+tax.*?refund", 85, "Income tax scam"),
        
        // Job Scams (70 points)
        Pattern("work\\s+from\\s+home.*?earn", 70, "Work from home scam"),
        Pattern("registration\\s+fee.*?job", 75, "Job registration scam"),
        
        // Investment Scams (75 points)
        Pattern("invest.*?guaranteed.*?double", 75, "Investment scam"),
        Pattern("crypto.*?profit.*?guaranteed", 70, "Crypto scam"),
        
        // Emergency/Threat (40-85 points)
        Pattern("account.*?within\\s+24\\s+hours", 40, "Urgency tactic"),
        Pattern("last\\s+chance|last\\s+warning", 45, "Threat tactic"),
        Pattern("security\\s+breach", 85, "Security breach scam"),
        
        // Tech Support Scams (95 points)
        Pattern("anydesk|teamviewer|remote", 95, "Remote access scam"),
        Pattern("install.*?app.*?refund", 90, "Fake app scam"),
        
        // Delivery Scams (65 points)
        Pattern("package.*?pending.*?custom", 65, "Package scam"),
        Pattern("courier.*?pending.*?pay", 65, "Courier scam"),
        
        // Loan Scams (55 points)
        Pattern("loan.*?approved.*?instant", 55, "Loan scam"),
        Pattern("credit.*?approved", 55, "Credit scam"),
        
        // Money Transfer (90 points)
        Pattern("send\\s+money|transfer\\s+money", 90, "Money transfer scam"),
        Pattern("refund.*?otp", 95, "Refund OTP scam"),
        
        // Hindi/Hinglish patterns
        Pattern("aap.*?jeet.*?gaye", 100, "Prize scam (Hindi)"),
        Pattern("otp.*?bhej.*?dijiye", 100, "OTP request (Hindi)"),
        Pattern("kyc.*?update.*?karein", 75, "KYC update (Hindi)")
    )
    
    data class Pattern(
        val regex: String,
        val weight: Int,
        val reason: String
    )
    
    fun analyzeSMS(sender: String, content: String): FraudResult {
        var score = 0
        val reasons = mutableListOf<String>()
        val lowerContent = content.lowercase()
        val lowerSender = sender.lowercase()
        
        // Check fraud patterns
        fraudPatterns.forEach { pattern ->
            val regex = Regex(pattern.regex, RegexOption.IGNORE_CASE)
            if (regex.containsMatchIn(lowerContent)) {
                score += pattern.weight
                reasons.add(pattern.reason)
            }
        }
        
        // Check sender
        if (isSuspiciousSender(sender)) {
            score += 40
            reasons.add("Suspicious sender ID")
        }
        
        // Check if legitimate sender
        if (isLegitimateSender(sender) && isTransactionalMessage(content)) {
            score -= 50 // Reduce score for legitimate transactional messages
        }
        
        // Cap score at 100
        score = score.coerceAtMost(100)
        
        // Determine risk level
        val riskLevel = when {
            score >= 80 -> RiskLevel.CRITICAL
            score >= 60 -> RiskLevel.HIGH
            score >= 40 -> RiskLevel.SUSPICIOUS
            score >= 20 -> RiskLevel.CAREFUL
            else -> RiskLevel.SAFE
        }
        
        return FraudResult(score, riskLevel, reasons)
    }
    
    private fun isSuspiciousSender(sender: String): Boolean {
        // Check for suspicious patterns
        return when {
            sender.contains("WINNER", ignoreCase = true) -> true
            sender.contains("PRIZE", ignoreCase = true) -> true
            sender.matches(Regex("^\\+91\\d{10}$")) -> true // Personal number
            sender.matches(Regex("^[A-Z]{2}-[A-Z0-9]+$")) -> true // AD-WINNER format
            else -> false
        }
    }
    
    private fun isLegitimateSender(sender: String): Boolean {
        return legitimateSenders.any { 
            sender.contains(it, ignoreCase = true) 
        }
    }
    
    private fun isTransactionalMessage(content: String): Boolean {
        val transactionalKeywords = listOf(
            "credited", "debited", "balance", "transaction",
            "payment", "received", "sent"
        )
        return transactionalKeywords.any { 
            content.contains(it, ignoreCase = true) 
        }
    }
}

