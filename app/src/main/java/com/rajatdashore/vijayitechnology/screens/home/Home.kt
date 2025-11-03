package com.rajatdashore.vijayitechnology.screens.home

import android.widget.Toast
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.google.accompanist.placeholder.placeholder
import com.rajatdashore.vijayitechnology.data.viewModel.AppViewModel
import com.rajatdashore.vijayitechnology.models.Release
import com.rajatdashore.vijayitechnology.models.TvShowModelItem
import com.rajatdashore.vijayitechnology.screens.items.MovieItem
import com.rajatdashore.vijayitechnology.screens.items.TvShowItem
import com.rajatdashore.vijayitechnology.utils.NetworkUtils
import ir.kaaveh.sdpcompose.sdp
import ir.kaaveh.sdpcompose.ssp

@Composable
fun Home(navController: NavController, appViewModel: AppViewModel = hiltViewModel()) {
    val context = LocalContext.current.applicationContext
    val movieResponse = appViewModel.movieList.observeAsState()
    val movies = movieResponse.value?.releases ?: emptyList()
    val tvShowResponse = appViewModel.tvShowList.observeAsState()
    val tvShow = tvShowResponse.value ?: emptyList()
    appViewModel.isLoading
    var switchCheckedState by remember { mutableStateOf(true) }
    var appbarName by remember { mutableStateOf("Movies") }

    LaunchedEffect(Unit) {
        appViewModel.fetchAllContent()
    }
    if (!NetworkUtils.isInternetAvailable(context)) {
        HomeShimmerView()
        Toast.makeText(context, "No internet connection", Toast.LENGTH_SHORT).show()
    } else {
        if (movies.isEmpty() && tvShow.isEmpty()) {
            HomeShimmerView()
            appViewModel.fetchAllContent()
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(10.sdp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(20.sdp))
                Row(modifier = Modifier.align(alignment = Alignment.End)) {
                    Text(text = appbarName, fontSize = 22.ssp)
                    Spacer(modifier = Modifier.width(20.sdp))
                    Switch(checked = switchCheckedState, onCheckedChange = {
                        switchCheckedState = it
                        if (switchCheckedState) {
                            appbarName = "Movies"

                        } else {
                            appbarName = "Tv Show"
                        }
                    })
                }
                Spacer(modifier = Modifier.height(21.sdp))
                if (switchCheckedState) {
                    movieUI(movies, navController)
                } else {
                    showTvUI(tvShow, navController)
                }
            }
        }
    }
}

@Composable
fun HomeShimmerView() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(10.sdp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(20.sdp))
        // For the shimmer effect but not working yet
        Row(modifier = Modifier.align(alignment = Alignment.End)) {
            Box(
                modifier = Modifier
                    .width(70.sdp)
                    .height(25.sdp)

            ) {
            }
            Spacer(modifier = Modifier.width(30.sdp))
            Box(
                modifier = Modifier
                    .width(40.sdp)
                    .placeholder(visible = true, color = Color.LightGray)
                    .height(25.sdp)
            ) {

            }

        }
        Spacer(modifier = Modifier.height(21.sdp))

        LazyVerticalGrid(columns = GridCells.Fixed(2)) {
            items(8) { index ->
                ShimmerHome()
            }
        }
        //  appViewModel.fetchAllContent()// Data will load through this api call
    }
}


@Composable
fun movieUI(movies: List<Release>, navController: NavController) {
    var count = 0


    LazyVerticalGrid(columns = GridCells.Fixed(2)) {
        items(movies.size, key = { count++ }) { index ->
            MovieItem(movies[index], navController)
        }
    }
}

@Composable
fun showTvUI(tvShow: List<TvShowModelItem>, navController: NavController) {
    var count = 0


    LazyVerticalGrid(columns = GridCells.Fixed(2)) {
        items(tvShow.size, key = { count++ }) { index ->
            TvShowItem(tvShow[index], navController)
        }
    }


}
