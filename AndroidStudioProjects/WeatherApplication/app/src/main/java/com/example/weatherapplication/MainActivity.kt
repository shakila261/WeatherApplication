package com.example.weatherapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.weatherapplication.navigation.AppNavigation
import com.example.weatherapplication.view.homescreen.HomeScreen
import com.example.weatherapplication.view.searchscreen.SearchScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {


            AppNavigation()
//            val navController=rememberNavController()
//
//            NavHost(
//                navController = navController,
//                startDestination = "home"
//            ) {
//
//                composable("home") {
//                    HomeScreen(
//                        navController = navController,
//                        lat = 16.70,
//                        lon = 74.24
//                    )
//                }
//
//                composable("search") {
//                    SearchScreen()
//                }
//            }

//            HomeScreen(
//                navController = rememberNavController(),
//                lat = 16.70,
//                lon = 74.24
//            )
//            HomeScreen()
//
//
//            NavHost(
//                navController=navController,
//                startDestination = "home"
//            ){
//                composable("home") {
//                    HomeScreen(navController)
//                }
//
//                composable("search") {
//                    SearchScreen(navController)
//                }
//
//                composable("searchDetail") {
//                    SearchScreenDetail(navController)
//                }
//
//                composable("feedback") {
//                    FeedBackScreen()
//                }

            }


//            SearchScreenDetail()
//            FeedBackScreen()

        }
    }





