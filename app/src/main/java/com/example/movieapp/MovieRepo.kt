package com.example.movieapp

class MovieRepo {
    suspend fun fetchUpcomingMovie() : ApiResponse
    {
        return RetrofitInstance.apiep.getUpcomingMovie( "cc388efaacc4210494dc894405a190fb")
    }
    suspend fun fetchPopularMovie() : ApiResponse
    {
        return RetrofitInstance.apiep.getPopularMovie("cc388efaacc4210494dc894405a190fb" )
    }

}