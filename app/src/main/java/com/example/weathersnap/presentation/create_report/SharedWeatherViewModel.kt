package com.example.weathersnap.presentation.create_report

import androidx.lifecycle.ViewModel
import com.example.weathersnap.domain.model.Weather
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class SharedWeatherViewModel : ViewModel() {

    private val _selectedWeather =
        MutableStateFlow<Weather?>(null)

    val selectedWeather: StateFlow<Weather?> =
        _selectedWeather.asStateFlow()

    fun setWeather(
        weather: Weather
    ) {

        _selectedWeather.value = weather
    }
}