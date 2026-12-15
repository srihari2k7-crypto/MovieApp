package com.example.movieapp

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.Serializer

@Serializable
data class Movie(
    val title: String,
    @SerialName("poster_path")val posterPath: String,
    @SerialName("vote_average")val voteAverage: Double,
    val overview : String

)