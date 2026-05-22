package com.example.weathersnap.data.mapper

import com.example.weathersnap.data.model.CityDto
import com.example.weathersnap.data.model.WeatherResponseDto
import com.example.weathersnap.domain.model.City
import com.example.weathersnap.domain.model.Weather

fun CityDto.toCity(): City {

    return City(
        name = name ?: "",
        latitude = latitude ?: 0.0,
        longitude = longitude ?: 0.0,
        country = country ?: "",
        state = admin1
    )
}

fun WeatherResponseDto.toWeather(
    cityName: String
): Weather {

    return Weather(

        cityName = cityName,

        temperature = current?.temperature ?: 0.0,

        humidity = current?.humidity ?: 0,

        pressure = current?.pressure ?: 0.0,

        windSpeed = current?.windSpeed ?: 0.0,

        condition = getWeatherCondition(
            current?.temperature ?: 0.0
        )
    )
}

private fun getWeatherCondition(
    temperature: Double
): String {

    return when {

        temperature <= 10 -> "Cold"

        temperature in 11.0..24.0 -> "Cloudy"

        else -> "Sunny"
    }
}