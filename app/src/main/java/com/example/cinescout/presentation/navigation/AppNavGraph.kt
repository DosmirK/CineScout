package com.example.cinescout.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.cinescout.presentation.screens.details.MovieDetailsScreen
import com.example.cinescout.presentation.screens.favorites.FavoritesScreen
import com.example.cinescout.presentation.screens.main.MovieListScreen
import com.example.cinescout.presentation.viewmodel.MainViewModel

@Composable
fun AppNavGraph(navController: NavHostController) {

    NavHost(
        navController = navController,
        startDestination = "main"
    ) {

        composable("main") {
            val viewModel: MainViewModel = hiltViewModel()
            MovieListScreen(
                viewModel = viewModel,
                onMovieClick = { movieId ->
                    navController.navigate("details/$movieId")
                },
                onFavoritesClick = {
                    navController.navigate("favorites")
                }
            )
        }

        composable("details/{movieId}") {
            val id = it.arguments?.getString("movieId")!!.toInt()
            MovieDetailsScreen(id)
        }

        composable("favorites") {
            FavoritesScreen(
                onMovieClick = { movieId ->
                    navController.navigate("details/$movieId")
                }
            )
        }
    }
}