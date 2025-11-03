package com.rajatdashore.vijayitechnology.data.repo

import android.util.Log
import com.rajatdashore.vijayitechnology.data.remote.api.ApiService
import com.rajatdashore.vijayitechnology.data.remote.api.Endpoints
import com.rajatdashore.vijayitechnology.models.MovieModel
import com.rajatdashore.vijayitechnology.models.TvShowModel
import javax.inject.Inject

class Repository @Inject constructor(private val api: ApiService) {
    suspend fun getMovies(): MovieModel? {
        return try {
            val response = api.getMovie(Endpoints.End_Point)
            if (response.isSuccessful) {
                response.body()
            } else {
                Log.d("Repo", "Error 1: ${response.message()} ")
                null
            }
        } catch (e: Exception) {
            Log.d("Repo", "Error 2: ${e.localizedMessage} ")
            null
        }
    }

    suspend fun getTvShow(): TvShowModel? {
        return try {
            val response = api.getTvShow(Endpoints.End_Point)
            if (response.isSuccessful) {
                response.body()
            } else {
                Log.d("Repo", "Error 3: ${response.message()} ")
                null
            }
        } catch (e: Exception) {
            Log.d("Repo", "Error 4: ${e.message} ")
            null
        }

    }
}