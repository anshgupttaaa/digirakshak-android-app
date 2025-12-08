package com.digirakshak.app.utils

import android.graphics.Bitmap
import com.google.android.gms.tasks.Tasks
import com.google.mlkit.vision.common.InputImage
import com.google.mlkit.vision.text.TextRecognition
import com.google.mlkit.vision.text.TextRecognizer
import com.google.mlkit.vision.text.latin.TextRecognizerOptions
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class OCRScanner {
    
    // Use Latin text recognizer which supports multiple languages including Hindi
    private val textRecognizer: TextRecognizer = TextRecognition.getClient(TextRecognizerOptions.DEFAULT_OPTIONS)
    
    suspend fun extractText(bitmap: Bitmap, useHindi: Boolean = false): String = withContext(Dispatchers.IO) {
        return@withContext try {
            val image = InputImage.fromBitmap(bitmap, 0)
            val result = Tasks.await(textRecognizer.process(image))
            result.text ?: ""
        } catch (e: Exception) {
            e.printStackTrace()
            ""
        }
    }
    
    suspend fun extractTextFromImage(image: InputImage, useHindi: Boolean = false): String = withContext(Dispatchers.IO) {
        return@withContext try {
            val result = Tasks.await(textRecognizer.process(image))
            result.text ?: ""
        } catch (e: Exception) {
            e.printStackTrace()
            ""
        }
    }
}

