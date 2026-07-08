package com.example.myrrawidget.model

data class WeatherUiModel(
    val city: String,
    val temperature: Double,
    val condition: String,
    val conditionCode: Int,
    val isDay: Boolean,
    val localTime: String
)