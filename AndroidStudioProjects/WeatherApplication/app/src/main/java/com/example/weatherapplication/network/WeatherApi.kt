package com.example.weatherapplication.network

import com.example.weatherapplication.Modal.WeatherResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApi {

    @GET("v1/forecast")
    suspend fun getWeather(
        @Query("latitude") lat: Double,
        @Query("longitude") lon: Double,
        @Query("current_weather") current: Boolean = true,
        @Query("hourly") hourly: String = "temperature_2m,weathercode,relativehumidity_2m,precipitation_probability",
        @Query("daily") daily: String = "weathercode,temperature_2m_max,temperature_2m_min",

    ): WeatherResponse





}
