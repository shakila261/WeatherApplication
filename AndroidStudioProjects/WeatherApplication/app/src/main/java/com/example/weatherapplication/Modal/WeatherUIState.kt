package com.example.weatherapplication.Modal

sealed class WeatherUIState<out T> {
    object Loading : WeatherUIState<Nothing>()
    data class Success<T>(val data: T) : WeatherUIState<T>()
    data class Error(val message: String) : WeatherUIState<Nothing>()
}