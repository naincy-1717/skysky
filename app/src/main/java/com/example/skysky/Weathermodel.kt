package com.example.skysky

import com.google.gson.annotations.SerializedName

data class WeatherResponse(
    val name: String,
    val main: MainData,
    val weather: List<WeatherData>,
    val wind: WindData,
    val sys: Sys,
)

data class MainData(
    val temp: Double,
    val humidity: Int,
)

data class WeatherData(
    val main: String,
    val description: String,
    val icon: String,
)

data class WindData(
    val speed: Double,
)

data class CitySearchResult(
    val name: String,
    val state: String?,
    val country: String,
    val lat: Double,
    val lon: Double,
)

data class Sys(
    val country: String,
)

data class ForecastResponse(
    val list: List<ForecastItem>,
)

data class ForecastItem(
    @SerializedName("dt_txt")
    val dtTxt: String,
    val main: MainData,
    val weather: List<WeatherData>,
)