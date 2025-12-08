package com.digirakshak.app.utils

import android.content.Context
import com.digirakshak.app.R

class LocalTranslations(private val context: Context) {
    
    private val languageManager = LanguageManager(context)
    
    fun getString(key: String): String {
        val lang = languageManager.getCurrentLanguage()
        return when (lang) {
            LanguageManager.Language.HINDI -> getHindiString(key)
            LanguageManager.Language.PUNJABI -> getPunjabiString(key)
            LanguageManager.Language.TAMIL -> getTamilString(key)
            LanguageManager.Language.TELUGU -> getTeluguString(key)
            LanguageManager.Language.KANNADA -> getKannadaString(key)
            LanguageManager.Language.MALAYALAM -> getMalayalamString(key)
            LanguageManager.Language.BENGALI -> getBengaliString(key)
            LanguageManager.Language.GUJARATI -> getGujaratiString(key)
            LanguageManager.Language.MARATHI -> getMarathiString(key)
            LanguageManager.Language.ODIA -> getOdiaString(key)
            LanguageManager.Language.ASSAMESE -> getAssameseString(key)
            LanguageManager.Language.URDU -> getUrduString(key)
            LanguageManager.Language.SANSKRIT -> getSanskritString(key)
            LanguageManager.Language.KONKANI -> getKonkaniString(key)
            LanguageManager.Language.MANIPURI -> getManipuriString(key)
            else -> getEnglishString(key)
        }
    }
    
    private fun getEnglishString(key: String): String {
        return when (key) {
            "app_name" -> "DigiRakshak"
            "app_tagline" -> "Your Personal Security Shield"
            "scan_sms" -> "Scan SMS"
            "take_photo" -> "Take Photo"
            "upload_image" -> "Upload Image"
            "paste_clipboard" -> "Paste from Clipboard"
            "fraud_detected" -> "Fraud Detected!"
            "safe_message" -> "Safe Message"
            "risk_critical" -> "Critical Danger"
            "risk_high" -> "High Risk"
            "risk_suspicious" -> "Suspicious"
            "risk_careful" -> "Be Careful"
            "risk_safe" -> "Safe"
            "home" -> "Home"
            "scanner" -> "Scanner"
            "community" -> "Community"
            "emergency" -> "Emergency"
            "settings" -> "Settings"
            "ai_assistant" -> "AI Assistant"
            "analytics" -> "Analytics"
            "select_language" -> "Select Language"
            "continue" -> "Continue"
            "greeting" -> "Hello"
            "recent_scans" -> "Recent Scans"
            "no_scans" -> "No scans yet"
            "total_scans" -> "Total Scans"
            "fraud_detected_count" -> "Fraud Detected"
            "safety_score" -> "Safety Score"
            else -> key
        }
    }
    
    private fun getHindiString(key: String): String {
        return when (key) {
            "app_name" -> "डिजी रक्षक"
            "app_tagline" -> "आपका अपना सुरक्षा कवच"
            "scan_sms" -> "SMS स्कैन करें"
            "take_photo" -> "फोटो लें"
            "upload_image" -> "छवि अपलोड करें"
            "paste_clipboard" -> "क्लिपबोर्ड से पेस्ट करें"
            "fraud_detected" -> "धोखाधड़ी का पता चला!"
            "safe_message" -> "सुरक्षित संदेश"
            "risk_critical" -> "गंभीर खतरा"
            "risk_high" -> "उच्च जोखिम"
            "risk_suspicious" -> "संदिग्ध"
            "risk_careful" -> "सावधान रहें"
            "risk_safe" -> "सुरक्षित"
            "home" -> "होम"
            "scanner" -> "स्कैनर"
            "community" -> "समुदाय"
            "emergency" -> "आपातकाल"
            "settings" -> "सेटिंग्स"
            "ai_assistant" -> "AI सहायक"
            "analytics" -> "विश्लेषण"
            "select_language" -> "भाषा चुनें"
            "continue" -> "जारी रखें"
            "greeting" -> "नमस्ते"
            "recent_scans" -> "हाल की स्कैन"
            "no_scans" -> "अभी तक कोई स्कैन नहीं"
            "total_scans" -> "कुल स्कैन"
            "fraud_detected_count" -> "धोखाधड़ी का पता चला"
            "safety_score" -> "सुरक्षा स्कोर"
            else -> getEnglishString(key)
        }
    }
    
    private fun getPunjabiString(key: String): String {
        return when (key) {
            "app_name" -> "ਡਿਜੀ ਰੱਖਿਅਕ"
            "app_tagline" -> "ਤੁਹਾਡੀ ਆਪਣੀ ਸੁਰੱਖਿਆ ਢਾਲ"
            "scan_sms" -> "SMS ਸਕੈਨ ਕਰੋ"
            "take_photo" -> "ਫੋਟੋ ਲਓ"
            "upload_image" -> "ਚਿੱਤਰ ਅਪਲੋਡ ਕਰੋ"
            "paste_clipboard" -> "ਕਲਿਪਬੋਰਡ ਤੋਂ ਪੇਸਟ ਕਰੋ"
            "greeting" -> "ਸਤ ਸ੍ਰੀ ਅਕਾਲ"
            else -> getEnglishString(key)
        }
    }
    
    private fun getTamilString(key: String): String {
        return when (key) {
            "app_name" -> "டிஜி ரட்சகர்"
            "app_tagline" -> "உங்கள் தனிப்பட்ட பாதுகாப்பு கேடயம்"
            "scan_sms" -> "SMS ஸ்கேன் செய்ய"
            "greeting" -> "வணக்கம்"
            else -> getEnglishString(key)
        }
    }
    
    private fun getTeluguString(key: String): String {
        return when (key) {
            "app_name" -> "డిజీ రక్షక్"
            "app_tagline" -> "మీ వ్యక్తిగత భద్రతా కవచం"
            "scan_sms" -> "SMS స్కాన్ చేయండి"
            "greeting" -> "నమస్కారం"
            else -> getEnglishString(key)
        }
    }
    
    private fun getKannadaString(key: String): String {
        return when (key) {
            "app_name" -> "ಡಿಜಿ ರಕ್ಷಕ"
            "app_tagline" -> "ನಿಮ್ಮ ವೈಯಕ್ತಿಕ ಭದ್ರತಾ ಕವಚ"
            "scan_sms" -> "SMS ಸ್ಕ್ಯಾನ್ ಮಾಡಿ"
            "greeting" -> "ನಮಸ್ಕಾರ"
            else -> getEnglishString(key)
        }
    }
    
    private fun getMalayalamString(key: String): String {
        return when (key) {
            "app_name" -> "ഡിജി രക്ഷക്"
            "app_tagline" -> "നിങ്ങളുടെ വ്യക്തിപരമായ സുരക്ഷാ പരിച"
            "scan_sms" -> "SMS സ്കാൻ ചെയ്യുക"
            "greeting" -> "നമസ്കാരം"
            else -> getEnglishString(key)
        }
    }
    
    private fun getBengaliString(key: String): String {
        return when (key) {
            "app_name" -> "ডিজি রক্ষক"
            "app_tagline" -> "আপনার ব্যক্তিগত নিরাপত্তা ঢাল"
            "scan_sms" -> "SMS স্ক্যান করুন"
            "greeting" -> "নমস্কার"
            else -> getEnglishString(key)
        }
    }
    
    private fun getGujaratiString(key: String): String {
        return when (key) {
            "app_name" -> "ડિજી રક્ષક"
            "app_tagline" -> "તમારું વ્યક્તિગત સુરક્ષા કવચ"
            "scan_sms" -> "SMS સ્કેન કરો"
            "greeting" -> "નમસ્તે"
            else -> getEnglishString(key)
        }
    }
    
    private fun getMarathiString(key: String): String {
        return when (key) {
            "app_name" -> "डिजी रक्षक"
            "app_tagline" -> "तुमचे वैयक्तिक सुरक्षा कवच"
            "scan_sms" -> "SMS स्कॅन करा"
            "greeting" -> "नमस्कार"
            else -> getEnglishString(key)
        }
    }
    
    private fun getOdiaString(key: String): String {
        return when (key) {
            "app_name" -> "ଡିଜି ରକ୍ଷକ"
            "app_tagline" -> "ଆପଣଙ୍କର ବ୍ୟକ୍ତିଗତ ସୁରକ୍ଷା ଢାଲ"
            "scan_sms" -> "SMS ସ୍କାନ୍ କରନ୍ତୁ"
            "greeting" -> "ନମସ୍କାର"
            else -> getEnglishString(key)
        }
    }
    
    private fun getAssameseString(key: String): String {
        return when (key) {
            "app_name" -> "ডিজি ৰক্ষক"
            "app_tagline" -> "আপোনাৰ ব্যক্তিগত সুৰক্ষা ঢাল"
            "scan_sms" -> "SMS স্কেন কৰক"
            "greeting" -> "নমস্কাৰ"
            else -> getEnglishString(key)
        }
    }
    
    private fun getUrduString(key: String): String {
        return when (key) {
            "app_name" -> "ڈیجی رکشک"
            "app_tagline" -> "آپ کی ذاتی حفاظتی ڈھال"
            "scan_sms" -> "SMS اسکین کریں"
            "greeting" -> "السلام علیکم"
            else -> getEnglishString(key)
        }
    }
    
    private fun getSanskritString(key: String): String {
        return when (key) {
            "app_name" -> "डिजी रक्षकः"
            "app_tagline" -> "भवतः व्यक्तिगत सुरक्षा कवचम्"
            "scan_sms" -> "SMS स्कैन करोतु"
            "greeting" -> "नमस्ते"
            else -> getEnglishString(key)
        }
    }
    
    private fun getKonkaniString(key: String): String {
        return when (key) {
            "app_name" -> "डिजी रक्षक"
            "app_tagline" -> "तुमचें वैयक्तिक सुरक्षा कवच"
            "scan_sms" -> "SMS स्कॅन करात"
            "greeting" -> "नमस्कार"
            else -> getEnglishString(key)
        }
    }
    
    private fun getManipuriString(key: String): String {
        return when (key) {
            "app_name" -> "ꯗꯤꯖꯤ ꯔꯥꯛꯁꯥꯛ"
            "app_tagline" -> "ꯅꯪꯒꯤ ꯁꯛꯇꯝꯒꯤ ꯁꯨꯔꯛꯁꯥ ꯀꯥꯕꯆ"
            "scan_sms" -> "SMS ꯁ꯭ꯀꯥꯟ ꯇꯧꯕꯤꯌꯨ"
            "greeting" -> "ꯈꯨꯔꯨꯝꯖꯔꯤ"
            else -> getEnglishString(key)
        }
    }
}

