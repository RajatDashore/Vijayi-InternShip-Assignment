package com.rajatdashore.vijayitechnology.data.remote.api

import com.rajatdashore.vijayitechnology.models.MovieModel
import com.rajatdashore.vijayitechnology.models.TvShowModel
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query


interface ApiService {
    @GET("releases/")
    suspend fun getMovie(
        @Query("apiKey") apiKey: String
    ): Response<MovieModel>


    @GET("sources")
    suspend fun getTvShow(
        @Query("apiKey") apiKey: String
    ): Response<TvShowModel>
}
