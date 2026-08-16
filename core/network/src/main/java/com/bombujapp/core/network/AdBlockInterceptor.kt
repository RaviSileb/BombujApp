package com.bombujapp.core.network

import okhttp3.Interceptor
import okhttp3.Response

class AdBlockInterceptor : Interceptor {
    private val blockedDomains = setOf(
        "doubleclick.net",
        "googlesyndication.com",
        "adsystem.com",
        "googleadservices.com"
    )

    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request()
        val url = request.url
        val host = url.host.lowercase()

        if (blockedDomains.any { host.contains(it, ignoreCase = true) }) {
            return chain.proceed(
                request.newBuilder()
                    .url("https://example.invalid/blocked")
                    .build()
            )
        }

        return chain.proceed(request)
    }
}
