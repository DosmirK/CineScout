package com.example.cinescout.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cinescout.data.api.mapper.toEntity
import com.example.cinescout.data.db.FavoriteMovieDao
import com.example.cinescout.domain.model.MovieDetails
import com.example.cinescout.domain.repository.MovieRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MovieDetailViewModel @Inject constructor(
    private val repository: MovieRepository,
    private val favoriteDao: FavoriteMovieDao
) : ViewModel() {

    private val _state = MutableStateFlow<MovieDetails?>(null)
    val state: StateFlow<MovieDetails?> = _state

    fun loadMovie(id: Int) {
        viewModelScope.launch {
            try {
                val movie = repository.getMovieDetails(id)
                _state.value = movie
            } catch (e: Exception) {
                // обработка ошибок
            }
        }
    }

    fun addToFavorites(movie: MovieDetails) {
        viewModelScope.launch {
            favoriteDao.insert(movie.toEntity())
        }
    }
}
