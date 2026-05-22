package com.example.weathersnap.domain.usecase

import com.example.weathersnap.domain.model.Weather
import com.example.weathersnap.domain.repository.WeatherRepository
import javax.inject.Inject

class GetWeatherUseCase @Inject constructor(
    private val repository: WeatherRepository
) {

    suspend operator fun invoke(
        latitude: Double,
        longitude: Double,
        cityName: String
    ): Weather {

        return repository.getWeather(
            latitude = latitude,
            longitude = longitude,
            cityName = cityName
        )
    }
}