package com.example.weatherapplication.Modal

data class WeatherResponse(
    val current_weather: CurrentWeather,
    val hourly: Hourly,
    val daily: Daily
)