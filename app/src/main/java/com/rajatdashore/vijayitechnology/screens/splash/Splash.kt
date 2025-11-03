package com.rajatdashore.vijayitechnology.screens.splash

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.navigation.NavController
import com.rajatdashore.vijayitechnology.R
import com.rajatdashore.vijayitechnology.navigation.Routes
import ir.kaaveh.sdpcompose.sdp
import ir.kaaveh.sdpcompose.ssp
import kotlinx.coroutines.delay


@Composable
fun Splash(navController: NavController) {

    LaunchedEffect(Unit) {
        delay(500)// for fast loading
        navController.navigate(Routes.Home.route) {
            launchSingleTop = true
            navController.popBackStack()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(10.sdp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(R.drawable.outline_movie_24),
            contentDescription = "Movie logo",
            modifier = Modifier.size(76.sdp)
        )
        Spacer(modifier = Modifier.height(10.sdp))

        Text(
            text = "Vijayi Technology",
            fontSize = 18.ssp,
            fontWeight = FontWeight.Bold
        )

    }
}
