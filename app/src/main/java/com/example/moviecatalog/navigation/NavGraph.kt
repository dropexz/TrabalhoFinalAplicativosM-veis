package com.example.moviecatalog.navigation

import android.window.SplashScreen
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.moviecatalog.ui.screens.*

@Composable
fun AppNavHost() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "splash") {
        composable("splash") {
            SplashScreen(
                onTimeout = { navController.navigate("home") }
            )
        }
        composable("home") {
            HomeScreen(
                onMovieClick = { id -> navController.navigate("details/$id") },
                onSearch = { navController.navigate("search") },
                onFavorites = { navController.navigate("favorites") }
            )
        }
        composable("search") {
            SearchScreen(onMovieClick = { id -> navController.navigate("details/$id") })
        }
        composable(
            "details/{movieId}",
            arguments = listOf(navArgument("movieId") { type = NavType.IntType })
        ) { backStackEntry ->
            val movieId = backStackEntry.arguments?.getInt("movieId") ?: 0
            DetailsScreen(movieId = movieId)
        }
        composable("favorites") {
            FavoritesScreen(onMovieClick = { id -> navController.navigate("details/$id") })
        }
    }
}
