package com.example.searchproject.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.searchproject.data.models.Screens
import com.example.searchproject.ui.screens.MovieScreen


@Composable
fun NavigationComposable(
    modifier: Modifier,
    navController: NavHostController
) {

    NavHost(
        modifier = modifier,
        startDestination = Screens.MOVIE,
        navController = navController
    ) {
        composable<Screens.MOVIE> {
//            val viewmodel = hiltVi
//            MovieScreen()
        }

        composable<Screens.MOVIE_DETAILS> {

        }
    }

}