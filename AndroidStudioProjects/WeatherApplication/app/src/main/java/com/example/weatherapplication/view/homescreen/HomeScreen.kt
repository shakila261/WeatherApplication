package com.example.weatherapplication.view.homescreen


import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.weatherapplication.R
import com.example.weatherapplication.viewMdel.WeatherViewModel

import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.example.weatherapplication.Modal.CityData
import com.example.weatherapplication.Modal.WeatherResponse
import com.example.weatherapplication.uistate.WeatherUIState

@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: WeatherViewModel = viewModel()
) {
    val lat = 16.70
    val lon = 74.24

    //   val data by viewModel.weather.collectAsState()
    val state by viewModel.weather.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.fetchWeather(lat, lon)
    }

    Scaffold(
        bottomBar = {
            BottomAppBar(
                containerColor = Color.Transparent,
                tonalElevation = 0.dp
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    IconButton(onClick = { }) {
                        Icon(
                            Icons.Filled.Home,
                            contentDescription = "Home",
                            tint = Color.White
                        )
                    }

                    IconButton(onClick = {
                        navController.navigate("search")
                    }) {
                        Icon(
                            Icons.Filled.Search,
                            contentDescription = "Search",
                            tint = Color.White
                        )
                    }

                    IconButton(onClick = { })
                    {
                        Icon(
                            Icons.Filled.Person,
                            contentDescription = "Profile",
                            tint = Color.White
                        )
                    }
                    IconButton(onClick = { }) {
                        Icon(
                            Icons.Filled.Notifications,
                            contentDescription = "Notification",
                            tint = Color.White
                        )
                    }

                }

            }
        }
    ) { innerPadding ->

        Box(modifier = Modifier.fillMaxSize()) {

            Image(
                painter = painterResource(R.drawable.background),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )

            //  data?.let { weather ->
            when (state) {
                is WeatherUIState.Loading ->
                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text("Loading...", color = Color.White)
                    }


                is WeatherUIState.Error -> {
                    val message = (state as WeatherUIState.Error).message

                    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Text(message, color = Color.Red)
                    }
                }


                is WeatherUIState.Success -> {

                    val weather = (state as WeatherUIState.Success<WeatherResponse>).data

                    Column(
                        modifier = Modifier
                            .padding(innerPadding)
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState()),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {

                        Spacer(modifier = Modifier.height(20.dp))

                        //  City
                        Text(
                            text = "Kolhapur",
                            color = Color.White,
                            fontSize = 20.sp
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        // Weather text
                        Text(
                            text = getWeatherText(weather.current_weather.weathercode),
                            color = Color.White
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        //  Weather icon
                        Image(
                            painter = painterResource(
                                getWeatherIcon(weather.current_weather.weathercode)
                            ),
                            contentDescription = null,
                            modifier = Modifier.size(80.dp)
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        //  Temperature
                        Text(
                            text = "${weather.current_weather.temperature.toInt()}°",
                            fontSize = 60.sp,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(20.dp))

                        //  Card (WeatherItem)
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp),
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = Color.White.copy(alpha = 0.15f)
                            )
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {

                                WeatherItem(
                                    R.drawable.umbrella,
                                    "${weather.hourly.precipitation_probability?.getOrNull(0) ?: "--"}%",
                                    "Rain"
                                )

                                WeatherItem(
                                    R.drawable.water,
                                    "${weather.hourly.relativehumidity_2m?.getOrNull(0) ?: "--"}%",
                                    "Humidity"
                                )

                                WeatherItem(
                                    R.drawable.wind,
                                    "${weather.current_weather.windspeed} km/h",
                                    "Wind"
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        //  Title
                        Text(
                            text = "Today",
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        //  Forecast (ForecastItem)
                        LazyRow(
                            modifier = Modifier.padding(start = 16.dp),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            items(weather.hourly.time.size) { i ->

                                val timeString = weather.hourly.time[i]

                                // Extract hour
                                val hour = timeString.substring(11, 13).toInt()

                                //Convert to AM/PM
                                val formattedTime = when {
                                    hour == 0 -> "12 AM"
                                    hour < 12 -> "$hour AM"
                                    hour == 12 -> "12 PM"
                                    else -> "${hour - 12} PM"
                                }

                                ForecastItem(

                                    time = formattedTime,
                                    icon = getWeatherIcon(weather.hourly.weathercode[i]),
                                    temp = "${weather.hourly.temperature_2m[i].toInt()}°"
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        Text(
                            text = "Other Cities",
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(start = 16.dp)
                        )


                        LazyRow(
                            modifier = Modifier.padding(start = 16.dp),
                            horizontalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            items(CityData.cityList) { city ->

                                var cityWeather by remember { mutableStateOf<WeatherResponse?>(null) }

                                LaunchedEffect(Unit) {
                                    cityWeather =
                                        viewModel.getWeatherByCity(city.latitude, city.longitude)
                                }

                                cityWeather?.let { w ->

                                    OtherCityItem(
                                        city = city.name,
                                        weather = getWeatherText(w.current_weather.weathercode),
                                        temp = "${w.current_weather.temperature.toInt()}°",
                                        icon = getWeatherIcon(w.current_weather.weathercode),
                                        onClick = {
                                            navController.navigate("detail/${city.latitude}/${city.longitude}")
                                        }

                                    )
                                }
                            }
                        }
                    }
                }

                else -> {

                }
            }
        }
    }


//    fun getWeatherText(code: Int): String {
//        return when (code) {
//            0 -> "Clear Sky"
//            1, 2 -> "Partly Cloudy"
//            3 -> "Cloudy"
//            45 -> "Fog"
//            80 -> "Rain"
//            else -> "Unknown"
//        }
//    }



}
fun getWeatherText(code: Int): String {
    return when (code) {
        0 -> "Clear Sky"
        1, 2 -> "Partly Cloudy"
        3 -> "Cloudy"
        45 -> "Fog"
        80 -> "Rain"
        else -> "Unknown"
    }
}

fun getWeatherIcon(code: Int): Int {
    return when (code) {
        0 -> R.drawable.rain
        1, 2 -> R.drawable.snowy
        3 -> R.drawable.cloudy
        45 -> R.drawable.cloudlight
        80 -> R.drawable.rainy
        else -> R.drawable.cloudsunny
    }
}