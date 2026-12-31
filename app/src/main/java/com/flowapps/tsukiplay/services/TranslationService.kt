package com.flowapps.tsukiplay.services

import com.google.mlkit.common.model.DownloadConditions
import com.google.mlkit.nl.translate.TranslateLanguage
import com.google.mlkit.nl.translate.Translation
import com.google.mlkit.nl.translate.TranslatorOptions
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

class TranslationService {
    private val options = TranslatorOptions.Builder()
        .setSourceLanguage(TranslateLanguage.ENGLISH)
        .setTargetLanguage(TranslateLanguage.PORTUGUESE)
        .build()

    private val translator = Translation.getClient(options)
    private val conditions = DownloadConditions.Builder().build()

    suspend fun translate(text: String?): String? {
        if (text.isNullOrBlank()) return text

        return try {
            suspendCancellableCoroutine { continuation ->
                translator.downloadModelIfNeeded(conditions)
                    .addOnSuccessListener {
                        if (continuation.isActive) {
                            continuation.resume(Unit)
                        }
                    }
                    .addOnFailureListener { e ->
                        if (continuation.isActive) {
                            continuation.resumeWithException(e)
                        }
                    }
            }

            suspendCancellableCoroutine { continuation ->
                translator.translate(text)
                    .addOnSuccessListener { translated ->
                        if (continuation.isActive) {
                            continuation.resume(translated)
                        }
                    }
                    .addOnFailureListener { e ->
                        if (continuation.isActive) {
                            continuation.resumeWithException(e)
                        }
                    }
            }
        } catch (_: Exception) {
            text
        }
    }

    fun close() {
        translator.close()
    }
}
