package com.example.cinescout.data.api

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.cinescout.data.api.mapper.toDomain
import com.example.cinescout.domain.model.MovieModel

class TmdbPagingSource(
    private val api: TmdbApi,
    private val query: String? = null
) : PagingSource<Int, MovieModel>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, MovieModel> {
        return try {
            val page = params.key ?: 1

            val response = if (query == null)
                api.getPopularMovies(page)
            else
                api.searchMovies(query, page)

            val movies = response.results.map { it.toDomain() }

            LoadResult.Page(
                data = movies,
                prevKey = if (page == 1) null else page - 1,
                nextKey = if (movies.isEmpty()) null else page + 1
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, MovieModel>): Int? = null
}