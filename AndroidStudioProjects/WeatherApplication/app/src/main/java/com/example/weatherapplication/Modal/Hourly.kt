package com.example.weatherapplication.Modal

data class Hourly (
    val time: List<String>,
    val temperature_2m: List<Double>,
    val relativehumidity_2m: List<Int>,
    val precipitation_probability: List<Int>,
    val weathercode: List<Int>
)
