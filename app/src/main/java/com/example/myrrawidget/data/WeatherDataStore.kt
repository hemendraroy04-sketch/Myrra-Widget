package com.example.myrrawidget.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import com.example.myrrawidget.model.CachedWeather
import kotlinx.coroutines.flow.first

private val Context.dataStore by preferencesDataStore("weather")

class WeatherDataStore(
    private val context: Context
) {

    suspend fun save(weather: CachedWeather) {

        context.dataStore.edit { prefs ->

            prefs[WeatherPreferences.CITY] = weather.city
            prefs[WeatherPreferences.TEMP] = weather.temperature
            prefs[WeatherPreferences.CONDITION] = weather.condition
            prefs[WeatherPreferences.CONDITION_CODE] = weather.conditionCode
            prefs[WeatherPreferences.IS_DAY] = weather.isDay
            prefs[WeatherPreferences.LOCAL_TIME] = weather.localTime
        }
    }

    suspend fun load(): CachedWeather? {

        val prefs = context.dataStore.data.first()

        val city =
            prefs[WeatherPreferences.CITY]
                ?: return null

        return CachedWeather(
            city = city,
            temperature = prefs[WeatherPreferences.TEMP] ?: 0.0,
            condition = prefs[WeatherPreferences.CONDITION] ?: "",
            conditionCode = prefs[WeatherPreferences.CONDITION_CODE] ?: 1000,
            isDay = prefs[WeatherPreferences.IS_DAY] ?: true,
            localTime = prefs[WeatherPreferences.LOCAL_TIME] ?: ""
        )
    }
}