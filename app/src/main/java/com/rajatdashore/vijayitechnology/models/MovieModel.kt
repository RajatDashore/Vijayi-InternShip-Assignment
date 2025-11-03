package com.rajatdashore.vijayitechnology.models

import androidx.compose.runtime.Immutable


@Immutable
data class MovieModel(
    val releases: List<Release>
)