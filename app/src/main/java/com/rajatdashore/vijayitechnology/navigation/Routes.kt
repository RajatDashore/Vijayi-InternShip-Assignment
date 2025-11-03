package com.rajatdashore.vijayitechnology.navigation


sealed class Routes(var route: String) {
    object Splash : Routes("splash")
    object Home : Routes("home")
    object MovieDetails : Routes("movie_details/{movie}")
    object TvShowDetails : Routes("tv_show_details/{tv}")
}