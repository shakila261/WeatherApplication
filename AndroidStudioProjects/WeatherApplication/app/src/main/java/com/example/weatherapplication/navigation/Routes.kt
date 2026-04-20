package com.example.weatherapplication.navigation

import kotlinx.serialization.Serializable

sealed interface Routes {

    @Serializable
  data object HomeGraph: Routes

    @Serializable
    data class SearchDetailScreen(val lat:Double,
                                  val lon:Double):Routes
}