package com.example.weathersnap.data.remote

import com.example.weathersnap.data.model.CitySearchResponseDto
import com.example.weathersnap.data.model.WeatherResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApi {

    @GET("v1/search")
    suspend fun searchCities(
        @Query("name") query: String,
        @Query("count") count: Int = 10,
        @Query("language") language: String = "en",
        @Query("format") format: String = "json"
    ): CitySearchResponseDto

    @GET("v1/forecast")
    suspend fun getWeather(
        @Query("latitude") latitude: Double,

        @Query("longitude") longitude: Double,

        @Query("current")
        current: List<String> = listOf(
            "temperature_2m",
            "relative_humidity_2m",
            "pressure_msl",
            "wind_speed_10m"
        )
    ): WeatherResponseDto
}