package com.rajatdashore.vijayitechnology.models

data class TvShowModelItem(
    val android_playstore_url: String,
    val id: Int,
    val ios_appstore_url: String,
    val logo_100px: String,
    val name: String,
    val regions: List<String>,
    val type: String
)