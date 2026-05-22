package com.example.weathersnap.data.repository

import com.example.weathersnap.data.remote.WeatherApi
import com.example.weathersnap.domain.model.City
import com.example.weathersnap.domain.model.Weather
import com.example.weathersnap.domain.repository.WeatherRepository
import com.example.weathersnap.data.mapper.toCity
import com.example.weathersnap.data.mapper.toWeather
import javax.inject.Inject
import javax.inject.Named

class WeatherRepositoryImpl @Inject constructor(

    @Named("geo")
    private val geoApi: WeatherApi,

    @Named("weather")
    private val weatherApi: WeatherApi

) : WeatherRepository
{

    // Cache for city suggestions
    private val cityCache =
        mutableMapOf<String, List<City>>()

    override suspend fun searchCities(
        query: String
    ): List<City> {

        // Return cached result if exists
        cityCache[query]?.let { cachedCities ->
            return cachedCities
        }

        val response = geoApi.searchCities(query)

        val cities = response.results
            ?.map { cityDto ->
                cityDto.toCity()
            }
            ?: emptyList()

        // Save in cache
        cityCache[query] = cities

        return cities
    }

    override suspend fun getWeather(
        latitude: Double,
        longitude: Double,
        cityName: String
    ): Weather {

        val response = weatherApi.getWeather(
            latitude = latitude,
            longitude = longitude
        )

        return response.toWeather(cityName)
    }
}