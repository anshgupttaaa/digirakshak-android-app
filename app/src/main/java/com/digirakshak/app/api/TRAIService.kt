package com.digirakshak.app.api

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface TRAIService {
    
    // TRAI SMS scanning API endpoint
    // Note: This is a placeholder - replace with actual TRAI API endpoints
    @GET("sms/scan")
    suspend fun scanSMS(
        @Query("sender") sender: String,
        @Query("content") content: String,
        @Query("timestamp") timestamp: Long
    ): Response<TRAIScanResponse>
    
    @GET("sms/validate")
    suspend fun validateSender(
        @Query("sender") sender: String
    ): Response<TRAIValidationResponse>
}

data class TRAIScanResponse(
    val isSpam: Boolean,
    val riskLevel: String,
    val category: String?,
    val confidence: Double
)

data class TRAIValidationResponse(
    val isValid: Boolean,
    val senderType: String?,
    val registered: Boolean
)

