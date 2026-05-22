package com.example.weathersnap.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.weathersnap.presentation.camera.CameraScreen
import com.example.weathersnap.presentation.create_report.CreateReportScreen
import com.example.weathersnap.presentation.create_report.CreateReportViewModel
import com.example.weathersnap.presentation.create_report.SharedReportViewModel
import com.example.weathersnap.presentation.create_report.SharedWeatherViewModel
import com.example.weathersnap.presentation.saved_reports.SavedReportsScreen
import com.example.weathersnap.presentation.weather.WeatherScreen

@Composable
fun AppNavGraph() {

    val navController = rememberNavController()

    val sharedWeatherViewModel:
            SharedWeatherViewModel = viewModel()

    val sharedReportViewModel =
        remember {
            SharedReportViewModel()
        }

    NavHost(
        navController = navController,
        startDestination = Routes.WeatherScreen.route
    ) {

        composable(
            Routes.WeatherScreen.route
        ) {

            WeatherScreen(
                navController = navController,
                sharedWeatherViewModel =
                sharedWeatherViewModel
            )
        }

        composable(
            Routes.CreateReportScreen.route
        ) {

            CreateReportScreen(
                navController = navController,
                sharedWeatherViewModel =
                sharedWeatherViewModel,
                sharedReportViewModel =
                sharedReportViewModel
            )
        }

        composable(
            Routes.CameraScreen.route
        ) {

            val createReportViewModel:
                    CreateReportViewModel =
                hiltViewModel()

            CameraScreen(
                navController = navController,
                createReportViewModel =
                createReportViewModel,
                sharedReportViewModel =
                sharedReportViewModel
            )
        }

        composable(
            Routes.SavedReportsScreen.route
        ) {

            SavedReportsScreen(onBackClick = {
                navController.popBackStack()
            })
        }
    }
}