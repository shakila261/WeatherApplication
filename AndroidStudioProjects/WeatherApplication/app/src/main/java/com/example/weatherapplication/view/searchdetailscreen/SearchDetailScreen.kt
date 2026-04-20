package com.example.weatherapplication.view.searchdetailscreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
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
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import coil.util.CoilUtils.result
import com.example.weatherapplication.R
import com.example.weatherapplication.uistate.WeatherUIState
import com.example.weatherapplication.view.homescreen.WeatherItem
import com.example.weatherapplication.view.homescreen.getWeatherIcon
import com.example.weatherapplication.view.homescreen.getWeatherText
import com.example.weatherapplication.viewMdel.WeatherViewModel

@Composable
fun SearchScreenDetail(
    navController: NavHostController,
    lat: Double,
    lon: Double,
    viewModel: WeatherViewModel = viewModel()
) {

   // val weather by viewModel.weather.collectAsState()
    val state by viewModel.weather.collectAsState()

    LaunchedEffect(lat, lon) {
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
                        Icon(Icons.Filled.Home, "", tint = Color.White)
                    }
                    IconButton(onClick = { }) {
                        Icon(Icons.Filled.Search, "", tint = Color.White)
                    }
                    IconButton(onClick = { }) {
                        Icon(Icons.Filled.Person, "", tint = Color.White)
                    }
                    IconButton(onClick = { }) {
                        Icon(Icons.Filled.Notifications, "", tint = Color.White)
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

            Column(
                modifier = Modifier
                    .padding(innerPadding)
                    .fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {


                Row(
                    modifier = Modifier
                        .padding(top = 10.dp, start = 15.dp)
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    Box(
                        modifier = Modifier
                            .width(40.dp)
                            .background(
                                Color.White.copy(alpha = 0.2f),
                                RoundedCornerShape(12.dp)
                            )
                            .padding(8.dp)
                            .clickable { navController.popBackStack() }
                    ) {
                        Icon(
                            Icons.Default.ArrowBack,
                            contentDescription = "",
                            tint = Color.White
                        )
                    }

                    Text(
                        text = "7 Days Weather",
                        fontSize = 20.sp,
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(start = 80.dp)
                    )
                }

                //
               // weather?.let { w ->

                when (val result = state) {

                    is WeatherUIState.Loading -> {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("Loading...", color = Color.White)
                        }
                    }

                    is WeatherUIState.Error -> {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(result.message, color = Color.Red)
                        }
                    }
                    is WeatherUIState.Success -> {

                        val w = result.data
                        Card(
                            modifier = Modifier
                                .padding(12.dp)
                                .fillMaxWidth()
                                .height(260.dp),
                            shape = RoundedCornerShape(20.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = Color.White.copy(alpha = 0.15f)
                            )
                        ) {

                            Column {
                                val humidity = w.hourly.relativehumidity_2m.getOrNull(0) ?: 0
                                val rain = w.hourly.precipitation_probability.getOrNull(0) ?: 0

                                Row(verticalAlignment = Alignment.CenterVertically) {

                                    Image(
                                        painter = painterResource(
                                            getWeatherIcon(w.current_weather.weathercode)
                                        ),
                                        contentDescription = null,
                                        modifier = Modifier.size(160.dp)
                                    )

                                    val max = w.daily.temperature_2m_max[0]
                                    val min = w.daily.temperature_2m_min[0]



                                    Text(
                                        text = "${max.toInt()}°/${min.toInt()}°",
                                        fontSize = 28.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color.White
                                    )
                                }

                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(10.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    WeatherItem(
                                        R.drawable.umbrella,
                                        "$rain%",
                                        "Precipitation"
                                    )
                                    WeatherItem(
                                        R.drawable.water,
                                        "$humidity%",
                                        "Humidity"
                                    )
                                    WeatherItem(
                                        R.drawable.wind,
                                        "${w.current_weather.windspeed} km/h",
                                        "Wind"
                                    )
                                }
                            }
                        }


                        LazyColumn(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 10.dp)
                        ) {

                            item {
                                Text(
                                    text = "Temp: ${w.current_weather.temperature}°C",
                                    color = Color.White,
                                    fontSize = 20.sp,
                                    modifier = Modifier.padding(start = 16.dp)
                                )
                            }

                            items(w.daily.time.size) { index ->

                                DetailInformation(
                                    day = w.daily.time[index],
                                    img = getWeatherIcon(w.daily.weathercode[index]),
                                    season = getWeatherText(w.daily.weathercode[index]),
                                    lowTemp = "${w.daily.temperature_2m_min[index].toInt()}°",
                                    highTemp = "${w.daily.temperature_2m_max[index].toInt()}°"
                                )
                            }
                        }
                    }


                    else -> {}
                }
            }
        }
    }
}