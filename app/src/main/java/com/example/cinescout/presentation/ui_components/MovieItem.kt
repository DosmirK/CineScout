package com.example.cinescout.presentation.ui_components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.cinescout.domain.model.MovieModel

@Composable
fun MovieItem(movie: MovieModel, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(8.dp)
    ) {
        AsyncImage(
            model = movie.poster,
            contentDescription = null,
            modifier = Modifier.size(100.dp)
        )

        Column(
            modifier = Modifier.padding(start = 12.dp)
        ) {
            Text(movie.title, style = MaterialTheme.typography.titleMedium)
            Text("Дата: ${movie.releaseDate}")
            Text("Рейтинг: ${movie.rating}")
        }
    }
}