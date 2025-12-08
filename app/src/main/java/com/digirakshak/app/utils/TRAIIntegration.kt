package com.digirakshak.app.utils

import android.content.Context
import com.digirakshak.app.api.ApiClient
import com.digirakshak.app.api.TRAIService
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class TRAIIntegration(private val context: Context) {
    
    private val traiService: TRAIService = Retrofit.Builder()
        .baseUrl("https://api.trai.gov.in/") // Placeholder TRAI API URL
        .client(OkHttpClient.Builder()
            .addInterceptor(HttpLoggingInterceptor().apply { level = HttpLoggingInterceptor.Level.BODY })
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .build())
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(TRAIService::class.java)
    
    suspend fun scanSMS(sender: String, content: String): TRAIScanResult = withContext(Dispatchers.IO) {
        try {
            val response = traiService.scanSMS(
                sender = sender,
                content = content,
                timestamp = System.currentTimeMillis()
            )
            
            if (response.isSuccessful && response.body() != null) {
                val body = response.body()!!
                TRAIScanResult(
                    isSpam = body.isSpam,
                    riskLevel = body.riskLevel,
                    category = body.category,
                    confidence = body.confidence
                )
            } else {
                TRAIScanResult(
                    isSpam = false,
                    riskLevel = "UNKNOWN",
                    category = null,
                    confidence = 0.0
                )
            }
        } catch (e: Exception) {
            e.printStackTrace()
            TRAIScanResult(
                isSpam = false,
                riskLevel = "ERROR",
                category = null,
                confidence = 0.0
            )
        }
    }
    
    suspend fun validateSender(sender: String): TRAIValidationResult = withContext(Dispatchers.IO) {
        try {
            val response = traiService.validateSender(sender)
            
            if (response.isSuccessful && response.body() != null) {
                val body = response.body()!!
                TRAIValidationResult(
                    isValid = body.isValid,
                    senderType = body.senderType,
                    registered = body.registered
                )
            } else {
                TRAIValidationResult(
                    isValid = false,
                    senderType = null,
                    registered = false
                )
            }
        } catch (e: Exception) {
            e.printStackTrace()
            TRAIValidationResult(
                isValid = false,
                senderType = null,
                registered = false
            )
        }
    }
    
    data class TRAIScanResult(
        val isSpam: Boolean,
        val riskLevel: String,
        val category: String?,
        val confidence: Double
    )
    
    data class TRAIValidationResult(
        val isValid: Boolean,
        val senderType: String?,
        val registered: Boolean
    )
}

