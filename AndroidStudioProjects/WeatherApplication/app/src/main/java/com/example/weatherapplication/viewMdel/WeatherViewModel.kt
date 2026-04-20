package com.example.weatherapplication.viewMdel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapplication.Modal.City
import com.example.weatherapplication.Modal.CityData.cityList
import com.example.weatherapplication.Modal.WeatherResponse
import com.example.weatherapplication.repository.WeatherRepository
import com.example.weatherapplication.uistate.WeatherUIState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class WeatherViewModel: ViewModel() {


    private val repo = WeatherRepository()


private val _weatherState = MutableStateFlow<WeatherUIState<WeatherResponse>>(WeatherUIState.Initial)
    val weather: StateFlow<WeatherUIState<WeatherResponse>> = _weatherState


    fun fetchWeather(lat: Double, lon: Double)
    {
        viewModelScope.launch {
            try {
              //  _weatherState.value = repo.getWeather(lat, lon)
                val result = repo.getWeather(lat, lon)
                _weatherState.value = WeatherUIState.Success(result)

            } catch (e: Exception) {
              //  e.printStackTrace()
                _weatherState.value = WeatherUIState.Error(e.message ?: "Something went wrong")
            }
        }
    }

    suspend fun getWeatherByCity(lat: Double, lon: Double): WeatherResponse {
        return repo.getWeather(lat, lon)
    }





}