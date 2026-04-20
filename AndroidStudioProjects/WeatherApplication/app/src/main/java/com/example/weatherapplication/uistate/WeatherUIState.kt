package com.example.weatherapplication.uistate

sealed class WeatherUIState<out T>{

    object Initial: WeatherUIState<Nothing>()
        object Loading: WeatherUIState<Nothing>()
    data class Success<T>(val data:T): WeatherUIState<T>()
    data class Error(val message:String): WeatherUIState<Nothing>()


}