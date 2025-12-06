package com.example.cinescout.domain.model

data class MovieModel(
    val id: Int,
    val title: String,
    val poster: String?,
    val releaseDate: String,
    val rating: Double
)