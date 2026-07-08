package com.example.myrrawidget.model

data class Current(
    val temp_c: Double,
    val humidity: Int,
    val wind_kph: Double,
    val is_day: Int,
    val condition: Condition
)