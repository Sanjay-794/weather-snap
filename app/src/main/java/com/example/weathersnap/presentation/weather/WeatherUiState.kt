package com.example.weathersnap.presentation.weather

import com.example.weathersnap.domain.model.City
import com.example.weathersnap.domain.model.Weather

data class WeatherUiState(

    val query: String = "",

    val isLoading: Boolean = false,

    val cities: List<City> = emptyList(),

    val weather: Weather? = null,

    val error: String? = null
)