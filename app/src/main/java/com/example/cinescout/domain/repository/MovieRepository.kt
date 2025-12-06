package com.example.cinescout.domain.repository

import androidx.paging.PagingSource
import com.example.cinescout.domain.model.MovieDetails
import com.example.cinescout.domain.model.MovieModel

interface MovieRepository {
    fun getPopularMovies(): PagingSource<Int, MovieModel>
    fun searchMovies(query: String): PagingSource<Int, MovieModel>
    suspend fun getMovieDetails(id: Int): MovieDetails
}