package com.example.myrrawidget.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myrrawidget.model.WeatherResponse
import com.example.myrrawidget.repository.WeatherRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import com.example.myrrawidget.data.WeatherCache
import com.example.myrrawidget.model.CachedWeather
import androidx.lifecycle.AndroidViewModel
import com.example.myrrawidget.data.WeatherDataStore

class WeatherViewModel(
    private val context: android.app.Application
) : androidx.lifecycle.AndroidViewModel(context) {

    private val repository = WeatherRepository()
    private val weatherStore = WeatherDataStore(getApplication())

    private val _weather = MutableStateFlow<WeatherResponse?>(null)
    val weather: StateFlow<WeatherResponse?> = _weather

    fun loadWeather(
        context: Context,
        query: String
    ) {
        viewModelScope.launch {
            try {

                val response = repository.getWeather(query)

                _weather.value = response

                WeatherCache.save(
                    CachedWeather(
                        city = response.location.name,
                        temperature = response.current.temp_c,
                        condition = response.current.condition.text,
                        conditionCode = response.current.condition.code,
                        isDay = response.current.is_day == 1,
                        localTime = response.location.localtime
                    )
                )

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}