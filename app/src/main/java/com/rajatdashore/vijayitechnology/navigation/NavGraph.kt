package com.rajatdashore.vijayitechnology.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.google.gson.Gson
import com.rajatdashore.vijayitechnology.models.Release
import com.rajatdashore.vijayitechnology.models.TvShowModelItem
import com.rajatdashore.vijayitechnology.screens.home.Home
import com.rajatdashore.vijayitechnology.screens.items.MovieDetails
import com.rajatdashore.vijayitechnology.screens.items.TvShowDetails
import com.rajatdashore.vijayitechnology.screens.splash.Splash

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(navController, startDestination = Routes.Splash.route, builder = {
        composable(Routes.Splash.route) {
            Splash(navController)
        }
        composable(Routes.Home.route) {
            Home(navController)
        }
        composable(
            "${Routes.MovieDetails.route}/{movie}",
            arguments = listOf(navArgument("movie") { type = NavType.StringType })
        ) { backStackEntry ->
            val data = backStackEntry.arguments?.getString("movie")
            val listdata = Gson().fromJson(data, Release::class.java)
            MovieDetails(listdata)
        }

        composable(
            "${Routes.TvShowDetails.route}/{tv}",
            arguments = listOf(navArgument("tv") { type = NavType.StringType })
        ) { backStackEntry ->
            val data = backStackEntry.arguments?.getString("tv")
            val listdata = Gson().fromJson(data, TvShowModelItem::class.java)
            TvShowDetails(listdata)
        }
    })
}