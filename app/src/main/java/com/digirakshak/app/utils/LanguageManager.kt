package com.digirakshak.app.utils

import android.content.Context
import android.content.SharedPreferences

class LanguageManager(private val context: Context) {
    
    private val prefs: SharedPreferences = 
        context.getSharedPreferences("DigiRakshakPrefs", Context.MODE_PRIVATE)
    
    enum class Language(val code: String, val displayName: String) {
        ENGLISH("en", "English"),
        HINDI("hi", "हिंदी"),
        PUNJABI("pa", "ਪੰਜਾਬੀ"),
        TAMIL("ta", "தமிழ்"),
        TELUGU("te", "తెలుగు"),
        KANNADA("kn", "ಕನ್ನಡ"),
        MALAYALAM("ml", "മലയാളം"),
        BENGALI("bn", "বাংলা"),
        GUJARATI("gu", "ગુજરાતી"),
        BHOJPURI("bh", "भोजपुरी"),
        HARYANVI("hr", "हरियाणवी"),
        MARATHI("mr", "मराठी"),
        ODIA("or", "ଓଡ଼ିଆ"),
        ASSAMESE("as", "অসমীয়া"),
        URDU("ur", "اردو"),
        SANSKRIT("sa", "संस्कृतम्"),
        KONKANI("kok", "कोंकणी"),
        MANIPURI("mni", "ꯃꯤꯇꯩꯂꯣꯟ")
    }
    
    fun getCurrentLanguage(): Language {
        val langCode = prefs.getString("selected_language", "en") ?: "en"
        return Language.values().find { it.code == langCode } ?: Language.ENGLISH
    }
    
    fun setLanguage(language: Language) {
        prefs.edit().putString("selected_language", language.code).apply()
    }
    
    fun getLanguageCode(): String {
        return getCurrentLanguage().code
    }
}

