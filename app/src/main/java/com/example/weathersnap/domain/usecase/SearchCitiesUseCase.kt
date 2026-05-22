package com.example.weathersnap.domain.usecase

import com.example.weathersnap.domain.model.City
import com.example.weathersnap.domain.repository.WeatherRepository
import javax.inject.Inject

class SearchCitiesUseCase @Inject constructor(
    private val repository: WeatherRepository
) {

    suspend operator fun invoke(
        query: String
    ): List<City> {

        return repository.searchCities(query)
    }
}