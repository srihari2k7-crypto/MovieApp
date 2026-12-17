package com.example.movieapp.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Movie(
    val title: String,
    @SerialName("poster_path")val posterPath: String,
    @SerialName("vote_average")val voteAverage: Double,
    val overview : String

)
