package com.example.cinescout.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cinescout.data.db.FavoriteMovieDao
import com.example.cinescout.data.db.FavoriteMovieEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FavoritesViewModel @Inject constructor(
    private val dao: FavoriteMovieDao
) : ViewModel() {

    val favorites: StateFlow<List<FavoriteMovieEntity>> =
        dao.getAll().stateIn(
            viewModelScope,
            SharingStarted.Lazily,
            emptyList()
        )

    fun remove(movie: FavoriteMovieEntity) {
        viewModelScope.launch {
            dao.delete(movie)
        }
    }
}