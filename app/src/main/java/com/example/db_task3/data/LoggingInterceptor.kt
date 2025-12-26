package com.example.db_task3.data

import android.util.Log
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response

private const val INTERCEPTOR = "OKHTTP_LOG"

class LoggingInterceptor: Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val response = chain.proceed(chain.request())

        Log.d(INTERCEPTOR, "Status code: ${response.code}")
        return response
    }
}

val client = OkHttpClient.Builder()
    .addInterceptor(LoggingInterceptor())
    .build()

val request = Request.Builder()
    .url("https://www.publicobject.com/helloworld.txt")
    .header("User-Agent", "OkHttp Example")
    .build()
