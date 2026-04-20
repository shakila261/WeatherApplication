package com.example.weatherapplication.view.homescreen

import androidx.compose.foundation.layout.Row
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import com.example.weatherapplication.uistate.WeatherUIState
import com.example.weatherapplication.viewMdel.WeatherViewModel


@Composable
fun WeatherScreen(viewModel: WeatherViewModel){

    val state=viewModel.weather.collectAsState()

    val lat = 16.70
    val lon = 74.24
    LaunchedEffect(Unit) {
        viewModel.fetchWeather(lat, lon )
    }

    when(state){
        is WeatherUIState.Loading ->{
            Row(){
                CircularProgressIndicator()
            }
        }
    }

}