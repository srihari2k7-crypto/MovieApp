package com.example.movieapp.data.remote

import kotlinx.serialization.json.Json
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import okhttp3.MediaType.Companion.toMediaType
object RetrofitInstance
{
    private const val BASE_URL = "https://api.themoviedb.org/3/"
    private val json = Json {
        ignoreUnknownKeys = true
    }
    val apiep : RetrofitInterface by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
            .create(RetrofitInterface::class.java)
    }
}
