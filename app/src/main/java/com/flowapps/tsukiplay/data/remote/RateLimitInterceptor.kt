package com.flowapps.tsukiplay.data.remote

import okhttp3.Interceptor
import okhttp3.Response
import java.io.InterruptedIOException

class RateLimitInterceptor : Interceptor {
    private val lock = Any()
    private var lastRequestTime = 0L
    private val minIntervalMs = 350L

    override fun intercept(chain: Interceptor.Chain): Response {
        synchronized(lock) {
            val now = System.currentTimeMillis()
            val elapsed = now - lastRequestTime
            if (elapsed < minIntervalMs) {
                try {
                    Thread.sleep(minIntervalMs - elapsed)
                } catch (_: InterruptedIOException) {
                } catch (_: InterruptedException) {
                }
            }
            lastRequestTime = System.currentTimeMillis()
        }

        val request = chain.request()
        var response = chain.proceed(request)
        var retryCount = 0
        val maxRetries = 3

        while ((response.code == 429) && (retryCount < maxRetries)) {
            val retryAfterHeader = response.header("Retry-After")?.toLongOrNull()
            val waitTimeMs = (retryAfterHeader ?: (1L shl retryCount)) * 1000L

            response.close()
            retryCount++

            try {
                Thread.sleep(waitTimeMs)
            } catch (_: Exception) {
            }

            response = chain.proceed(request)
        }

        return response
    }
}
