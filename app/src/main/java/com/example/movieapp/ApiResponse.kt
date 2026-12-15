package com.example.movieapp

import kotlinx.serialization.Serializable

@Serializable
data class ApiResponse(
    val results: List<Movie>
) {
}