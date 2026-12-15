package com.example.movieapp

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query


interface RetrofitInterface {
    @GET("movie/popular")
    suspend fun getPopularMovie(

        @Query("api_key") apiKey : String
        ) : ApiResponse
    @GET("movie/upcoming")
    suspend fun getUpcomingMovie(

        @Query("api_key") apikey: String
    ): ApiResponse
}