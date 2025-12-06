package com.example.cinescout.presentation.screens.main

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.paging.LoadState
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.paging.compose.itemContentType
import androidx.paging.compose.itemKey
import com.example.cinescout.presentation.ui_components.MovieItem
import com.example.cinescout.presentation.viewmodel.MainViewModel

@Composable
fun MovieListScreen(
    viewModel: MainViewModel,
    onMovieClick: (Int) -> Unit
) {
    val movies = viewModel.movies.collectAsLazyPagingItems()

    LazyColumn {
        items(
            count = movies.itemCount,
            key = movies.itemKey { it.id },
            contentType = movies.itemContentType { "movie" }
        ) { index ->
            val movie = movies[index]
            if (movie != null) {
                MovieItem(movie = movie) {
                    onMovieClick(movie.id)
                }
            }
        }

        when {
            movies.loadState.append is LoadState.Loading -> {
                item {
                    CircularProgressIndicator(
                        modifier = androidx.compose.ui.Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    )
                }
            }
            movies.loadState.refresh is LoadState.Error -> {
                item {
                    Text(
                        text = "Ошибка загрузки",
                        modifier = androidx.compose.ui.Modifier
                            .fillMaxWidth()
                            .padding(16.dp)
                    )
                }
            }
        }
    }
}