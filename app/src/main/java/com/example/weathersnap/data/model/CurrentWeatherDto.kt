package com.example.weathersnap.data.model

import com.google.gson.annotations.SerializedName

data class CurrentWeatherDto(

    @SerializedName("temperature_2m")
    val temperature: Double?,

    @SerializedName("relative_humidity_2m")
    val humidity: Int?,

    @SerializedName("pressure_msl")
    val pressure: Double?,

    @SerializedName("wind_speed_10m")
    val windSpeed: Double?
)