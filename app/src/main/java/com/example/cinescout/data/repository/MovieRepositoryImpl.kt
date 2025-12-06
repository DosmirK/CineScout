package com.example.cinescout.data.repository

import androidx.paging.PagingSource
import com.example.cinescout.data.api.TmdbApi
import com.example.cinescout.data.api.TmdbPagingSource
import com.example.cinescout.data.api.mapper.toDomain
import com.example.cinescout.domain.model.MovieDetails
import com.example.cinescout.domain.model.MovieModel
import com.example.cinescout.domain.repository.MovieRepository
import javax.inject.Inject

class MovieRepositoryImpl @Inject constructor(
    private val api: TmdbApi
) : MovieRepository {

    override fun getPopularMovies(): PagingSource<Int, MovieModel> =
        TmdbPagingSource(api = api)

    override fun searchMovies(query: String): PagingSource<Int, MovieModel> =
        TmdbPagingSource(api = api, query = query)

    override suspend fun getMovieDetails(id: Int): MovieDetails {
        val dto = api.getMovieDetails(id)
        return dto.toDomain()
    }
}