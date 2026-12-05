package com.blueberryjoy.notes.retrofit

import com.blueberryjoy.notes.BuildConfig
import com.blueberryjoy.notes.auth.AuthManager
import com.blueberryjoy.notes.clerk.ClerkAuth
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import okhttp3.Interceptor
import okhttp3.Response

class AuthInterceptor : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request().newBuilder()
            .apply {
                addHeader("Authorization", AuthManager.getToken())
                addHeader("X-Client-Type", "android-app")
                addHeader("X-App-Version", BuildConfig.VERSION_NAME)
                addHeader("Content-Type", "application/json")
            }
            .build()

        CoroutineScope(Dispatchers.Main).launch {
            ClerkAuth.getToken()
        }

        return chain.proceed(request)
    }
}