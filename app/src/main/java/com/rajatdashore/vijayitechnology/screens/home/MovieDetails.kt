package com.rajatdashore.vijayitechnology.screens.items

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import coil.compose.AsyncImage
import com.rajatdashore.vijayitechnology.R
import com.rajatdashore.vijayitechnology.models.Release
import com.rajatdashore.vijayitechnology.utils.NetworkUtils
import ir.kaaveh.sdpcompose.sdp
import ir.kaaveh.sdpcompose.ssp


@Composable
fun MovieDetails(item: Release) {
    val state = rememberScrollState()
    val context = LocalContext.current.applicationContext


    if (!NetworkUtils.isInternetAvailable(context)) {
        Toast.makeText(context, "No internet connection", Toast.LENGTH_SHORT).show()
        ShimmerForDetails()
    } else {

        Column(
            modifier = Modifier.verticalScroll(state),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Card(
                border = BorderStroke(
                    width = 1.sdp, color = Color.LightGray
                ),
                elevation = CardDefaults.elevatedCardElevation(5.sdp),
                modifier = Modifier.align(alignment = Alignment.CenterHorizontally)
            ) {
                AsyncImage(
                    model = item.poster_url,
                    contentDescription = "Movie logo",
                    modifier = Modifier
                        .height(450.sdp)
                        .fillMaxWidth(),
                    contentScale = ContentScale.FillBounds,
                    placeholder = painterResource(R.drawable.outline_photo_24),
                    error = painterResource(R.drawable.outline_movie_24)
                )
            }

            Column(
                modifier = Modifier.padding(10.sdp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(10.sdp))
                Text(
                    text = "Movie name - " + item.title,
                    fontSize = 14.ssp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(10.sdp))
                Text(
                    text = "Source name - " + item.source_name,
                    fontSize = 12.ssp,
                    fontWeight = FontWeight.Normal
                )
                Spacer(modifier = Modifier.height(10.sdp))
                Text(
                    text = "Release date - " + item.source_release_date,
                    fontSize = 12.ssp,
                    fontWeight = FontWeight.Normal
                )

            }
        }
    }

}