package com.example.cinescout.domain.usecase

import androidx.paging.Pager
import androidx.paging.PagingConfig
import com.example.cinescout.domain.model.MovieModel
import com.example.cinescout.domain.repository.MovieRepository
import javax.inject.Inject

class GetPopularMoviesUseCase @Inject constructor(
    private val repository: MovieRepository
) {
    operator fun invoke(): Pager<Int, MovieModel> {
        return Pager(
            config = PagingConfig(pageSize = 20),
            pagingSourceFactory = { repository.getPopularMovies() }
        )
    }
}