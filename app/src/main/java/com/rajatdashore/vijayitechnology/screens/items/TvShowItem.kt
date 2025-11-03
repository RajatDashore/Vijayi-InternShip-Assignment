package com.rajatdashore.vijayitechnology.screens.items

import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.google.gson.Gson
import com.rajatdashore.vijayitechnology.R
import com.rajatdashore.vijayitechnology.models.TvShowModelItem
import com.rajatdashore.vijayitechnology.navigation.Routes
import ir.kaaveh.sdpcompose.sdp
import ir.kaaveh.sdpcompose.ssp


@Composable
fun TvShowItem(item: TvShowModelItem, navController: NavController) {
    Column(
        modifier = Modifier
            .padding(5.sdp)
            .width(150.sdp)
            .background(color = Color.White),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            onClick = {
                val items = Uri.encode(Gson().toJson(item))
                navController.navigate("${Routes.TvShowDetails.route}/$items")
            },
            border = BorderStroke(
                width = 1.sdp, color = Color.LightGray
            ),
            elevation = CardDefaults.elevatedCardElevation(5.sdp),
            modifier = Modifier.align(alignment = Alignment.CenterHorizontally)
        ) {
            AsyncImage(
                model = item.logo_100px,
                contentDescription = "Movie logo",
                modifier = Modifier
                    .height(170.sdp)
                    .width(120.sdp),
                contentScale = ContentScale.FillBounds,
                placeholder = painterResource(R.drawable.outline_photo_24),
                error = painterResource(R.drawable.outline_movie_24)
            )


        }
        Text(text = item.name, fontSize = 12.ssp, fontWeight = FontWeight.Bold)
    }

}