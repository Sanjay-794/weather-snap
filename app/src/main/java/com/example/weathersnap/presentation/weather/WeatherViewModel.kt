package com.example.weathersnap.presentation.weather

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weathersnap.domain.model.City
import com.example.weathersnap.domain.usecase.GetWeatherUseCase
import com.example.weathersnap.domain.usecase.SearchCitiesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WeatherViewModel @Inject constructor(

    private val searchCitiesUseCase: SearchCitiesUseCase,

    private val getWeatherUseCase: GetWeatherUseCase

) : ViewModel() {

    private val _uiState =
        MutableStateFlow(WeatherUiState())

    val uiState: StateFlow<WeatherUiState> =
        _uiState.asStateFlow()

    private var searchJob: Job? = null

    fun onQueryChanged(
        query: String
    ) {

        _uiState.value =
            _uiState.value.copy(
                query = query
            )

        if (query.length <= 2) {

            _uiState.value =
                _uiState.value.copy(
                    cities = emptyList()
                )

            return
        }

        searchJob?.cancel()

        searchJob = viewModelScope.launch {

            delay(300)

            searchCities(query)
        }
    }

    private suspend fun searchCities(
        query: String
    ) {

        try {

            _uiState.value =
                _uiState.value.copy(
                    isLoading = true,
                    error = null
                )

            val cities =
                searchCitiesUseCase(query)

            _uiState.value =
                _uiState.value.copy(
                    cities = cities,
                    isLoading = false
                )

        } catch (e: Exception) {

            _uiState.value =
                _uiState.value.copy(
                    isLoading = false,
                    error = e.message
                )
        }
    }

    fun fetchWeather(
        city: City
    ) {

        viewModelScope.launch {

            try {

                _uiState.value =
                    _uiState.value.copy(
                        isLoading = true,
                        error = null,
                        cities = emptyList()
                    )

                val weather =
                    getWeatherUseCase(
                        latitude = city.latitude,
                        longitude = city.longitude,
                        cityName = city.name
                    )

                _uiState.value =
                    _uiState.value.copy(
                        weather = weather,
                        isLoading = false
                    )

            } catch (e: Exception) {

                _uiState.value =
                    _uiState.value.copy(
                        isLoading = false,
                        error = e.message
                    )
            }
        }
    }
}