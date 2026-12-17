package com.example.movieapp.data.model

import kotlinx.serialization.Serializable

@Serializable
data class ApiResponse(
    val results: List<Movie>
) {
}
