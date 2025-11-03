package com.rajatdashore.vijayitechnology.screens.home

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.google.accompanist.placeholder.placeholder
import ir.kaaveh.sdpcompose.sdp

@Composable
fun ShimmerHome() {
    Column(
        modifier = Modifier
            .padding(5.sdp)
            .width(150.sdp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            onClick = { /* Do nothing for shimmer */ },
            border = BorderStroke(
                width = 1.sdp, color = Color.LightGray
            ),
            elevation = CardDefaults.elevatedCardElevation(5.sdp),
            modifier = Modifier.align(alignment = Alignment.CenterHorizontally)
        ) {
            Box(
                modifier = Modifier
                    .height(170.sdp)
                    .width(120.sdp)
                    .placeholder(
                        visible = true,
                        color = Color.LightGray,
                        // Optional: Add shimmer animation
                        shape = androidx.compose.foundation.shape.RoundedCornerShape(4.sdp),

                        // You can customize the animation
                        // animation = shimmerAnimation()
                    )
            )
        }

        // Text ke liye hai
        Box(
            modifier = Modifier
                .padding(top = 8.sdp)
                .height(16.sdp)
                .width(90.sdp)
                .placeholder(
                    visible = true,
                    color = Color.LightGray,
                    shape = androidx.compose.foundation.shape.RoundedCornerShape(4.sdp)
                )
        )
    }
}