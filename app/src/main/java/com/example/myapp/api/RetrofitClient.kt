package com.example.myapp.api

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit
import com.example.myapp.models.SearchResponse
import com.example.myapp.models.Query

object RetrofitClient {
    private const val BASE_URL = "https://en.wikipedia.org/"

    // Create logging interceptor
    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    // Create OkHttpClient with interceptor
    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .writeTimeout(30, TimeUnit.SECONDS)
        .build()

    // Create Retrofit instance
    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)  // Fixed: removed parameter name
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())  // Fixed: correct class name
        .build()

    // Lazy initialization of API service
    val wikimediaApiService: WikimediaApiService by lazy {
        retrofit.create(WikimediaApiService::class.java)
    }
}