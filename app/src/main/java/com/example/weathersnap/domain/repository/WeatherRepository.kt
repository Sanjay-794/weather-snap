package com.example.weathersnap.domain.repository

import com.example.weathersnap.domain.model.City
import com.example.weathersnap.domain.model.Weather

interface WeatherRepository {

    suspend fun searchCities(
        query: String
    ): List<City>

    suspend fun getWeather(
        latitude: Double,
        longitude: Double,
        cityName: String
    ): Weather

}