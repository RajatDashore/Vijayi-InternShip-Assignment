package com.rajatdashore.vijayitechnology.screens.items

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import ir.kaaveh.sdpcompose.sdp
import ir.kaaveh.sdpcompose.ssp

@Composable
fun ShimmerForDetails() {
    val state = rememberScrollState()

    Column(
        modifier = Modifier.verticalScroll(state),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Placeholder for image
        Card(
            border = BorderStroke(
                width = 1.sdp, color = Color.LightGray
            ),
            elevation = CardDefaults.elevatedCardElevation(5.sdp),
            modifier = Modifier.align(alignment = Alignment.CenterHorizontally)
        ) {
            Column(
                modifier = Modifier
                    .height(450.sdp)
                    .fillMaxWidth()
                    .background(Color.LightGray),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Check your internet connection",
                    color = Color.DarkGray,
                    fontSize = 14.ssp
                )
            }
        }


        Column(
            modifier = Modifier.padding(10.sdp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(10.sdp))


            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(20.sdp)
                    .background(Color.LightGray)
            ) {

            }

            Spacer(modifier = Modifier.height(10.sdp))

            Column(
                modifier = Modifier
                    .fillMaxWidth(0.8f)
                    .height(16.sdp)
                    .background(Color.LightGray)
            ) {}

            Spacer(modifier = Modifier.height(10.sdp))

            Column(
                modifier = Modifier
                    .fillMaxWidth(0.7f)
                    .height(16.sdp)
                    .background(Color.LightGray)
            ) {}
        }
    }
}