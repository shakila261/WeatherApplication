package com.example.weatherapplication.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.weatherapplication.view.homescreen.HomeScreen
import com.example.weatherapplication.view.searchdetailscreen.SearchScreenDetail
import com.example.weatherapplication.viewMdel.WeatherViewModel


@Composable
fun AppNavigation() {

    val navController = rememberNavController()
    val viewModel: WeatherViewModel = viewModel()



    NavHost(navController = navController, startDestination = "home") {

        composable("home") {
            HomeScreen(
                navController=navController,
                viewModel=viewModel)
        }


        composable(
            route = "detail/{lat}/{lon}",
            arguments = listOf(
                navArgument("lat") { type = NavType.StringType },
                navArgument("lon") { type = NavType.StringType }
            )
        ) { backStackEntry ->

            val lat = backStackEntry.arguments?.getString("lat")?.toDoubleOrNull() ?: 0.0
            val lon = backStackEntry.arguments?.getString("lon")?.toDoubleOrNull() ?: 0.0

            SearchScreenDetail(
                navController = navController,
                lat = lat,
                lon = lon,
                viewModel = viewModel
            )
        }
    }
}