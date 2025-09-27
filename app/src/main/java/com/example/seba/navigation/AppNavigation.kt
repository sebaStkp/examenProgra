package com.example.seba.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.seba.features.dollar.presentation.DollarScreen
import com.example.seba.features.github.presentation.GithubScreen
import com.example.seba.features.movie.presentation.PopularMoviesScreen
import com.example.seba.features.profile.aplication.ProfileScreen

@Composable
fun AppNavigation() {
    val navController: NavHostController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.PopularMovies.route
    ) {
        composable(Screen.Github.route) {
            GithubScreen(modifier = Modifier)
        }
//        composable(Screen.Home.route) {
//
//        }
        composable(Screen.Profile.route) {
            ProfileScreen()
        }

//        composable(Screen.CardExamples.route) { CardScreen() }

//        composable(Screen.Dollar.route) {
//            DollarScreen()
//        }

        composable(Screen.PopularMovies.route) {
            PopularMoviesScreen()
        }
        composable(Screen.Dollar.route) {
            DollarScreen()
        }
    }
}