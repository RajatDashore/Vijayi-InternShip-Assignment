package com.rajatdashore.vijayitechnology.data.viewModel

import android.util.Log
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.rajatdashore.vijayitechnology.data.repo.Repository
import com.rajatdashore.vijayitechnology.models.MovieModel
import com.rajatdashore.vijayitechnology.models.TvShowModel
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.launch


@HiltViewModel
class AppViewModel @Inject constructor(private val repo: Repository) : ViewModel() {

    private var _moviesList: MutableLiveData<MovieModel> = MutableLiveData()
    val movieList: LiveData<MovieModel> = _moviesList
    private var _tvShowList: MutableLiveData<TvShowModel> = MutableLiveData()
    var tvShowList: LiveData<TvShowModel> = _tvShowList
    private var _isLoading = mutableStateOf(true)
    var isLoading: State<Boolean> = _isLoading
    private var _errorMessage = mutableStateOf("")
    var errorMessage: State<String> = _errorMessage

    fun fetchAllContent() {
        _isLoading.value = true
        viewModelScope.launch {
            val movies = repo.getMovies()
            val tvShow = repo.getTvShow()


            movies?.let {
                _moviesList.value = it
            }

            tvShow.let {
                _tvShowList.value = it
            }
            _isLoading.value = false
            Log.d(
                "viewModel",
                "fetchAllContent: ${_tvShowList.value?.size}       ${_moviesList.value?.releases?.size}"
            )
        }
    }
}
