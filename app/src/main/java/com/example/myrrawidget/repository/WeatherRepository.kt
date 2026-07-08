package com.example.myrrawidget.repository

import com.example.myrrawidget.BuildConfig
import com.example.myrrawidget.model.WeatherResponse
import com.example.myrrawidget.network.RetrofitClient

class WeatherRepository {

    suspend fun getWeather(query: String): WeatherResponse {
        return RetrofitClient.api.getCurrentWeather(
            apiKey = BuildConfig.WEATHER_API_KEY,
            location = query
        )
    }
}