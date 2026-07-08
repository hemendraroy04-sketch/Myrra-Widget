package com.example.myrrawidget.data

import com.example.myrrawidget.model.CachedWeather

object WeatherCache {

    private var weather: CachedWeather? = null

    fun save(cachedWeather: CachedWeather) {
        weather = cachedWeather
    }

    fun get(): CachedWeather? {
        return weather
    }
}