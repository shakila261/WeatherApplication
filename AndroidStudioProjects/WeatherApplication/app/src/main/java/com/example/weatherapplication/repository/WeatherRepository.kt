package com.example.weatherapplication.repository

import com.example.weatherapplication.Modal.WeatherResponse
import com.example.weatherapplication.network.RetrofitInstance

class WeatherRepository {

    suspend fun getWeather(lat: Double, lon: Double): WeatherResponse {
        return RetrofitInstance.api.getWeather(lat,lon)
    }
}