package com.example.weathersnap.presentation.navigation

sealed class Routes(val route: String) {

    data object WeatherScreen : Routes("weather_screen")

    data object CreateReportScreen :
        Routes("create_report_screen")

    data object CameraScreen :
        Routes("camera_screen")

    data object SavedReportsScreen :
        Routes("saved_reports_screen")
}