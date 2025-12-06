package com.example.cinescout.data.api.mapper

import com.example.cinescout.data.api.TMDB_IMAGE_BASE
import com.example.cinescout.data.api.dto.MovieDetailsDto
import com.example.cinescout.data.api.dto.MovieDto
import com.example.cinescout.data.db.FavoriteMovieEntity
import com.example.cinescout.domain.model.MovieDetails
import com.example.cinescout.domain.model.MovieModel

fun MovieDto.toDomain() = MovieModel(
    id = id,
    title = title,
    poster = if (poster != null) TMDB_IMAGE_BASE + poster else null,
    releaseDate = releaseDate ?: "Unknown",
    rating = rating
)

fun MovieDetailsDto.toDomain(): MovieDetails {
    return MovieDetails(
        id = id,
        title = title,
        overview = overview ?: "",
        posterUrl = posterPath?.let { "https://image.tmdb.org/t/p/w500$it" },
        backdropUrl = backdropPath?.let { "https://image.tmdb.org/t/p/w780$it" },
        releaseDate = releaseDate ?: "Unknown",
        runtime = runtime ?: 0,
        rating = voteAverage
    )
}

fun MovieDetails.toEntity() = FavoriteMovieEntity(
    id = id,
    title = title,
    overview = overview,
    posterUrl = posterUrl,
    backdropUrl = backdropUrl,
    releaseDate = releaseDate,
    runtime = runtime,
    rating = rating
)