package com.example.myrrawidget.weather

import com.example.myrrawidget.model.WeatherUiModel

object BackgroundSelector {

    fun select(weather: WeatherUiModel): WeatherBackground {

        if (weather.conditionCode in WeatherCondition.THUNDER_CODES) {
            return WeatherBackground.THUNDERSTORM
        }

        if (weather.conditionCode in WeatherCondition.RAIN_CODES) {
            return WeatherBackground.RAIN
        }

        return when {

            weather.temperature <= 13 ->
                WeatherBackground.FREEZING_DAY

            weather.temperature <= 19 ->
                WeatherBackground.COLD_DAY


            weather.temperature <= 24 ->
                WeatherBackground.COOL_DAY

            weather.temperature <= 29 ->
                WeatherBackground.SPRING_DAY

            weather.temperature <= 35 ->
                WeatherBackground.BEACH_DAY

            weather.temperature <= 41 ->
                WeatherBackground.WARM_DAY

            else ->
                WeatherBackground.HOT_DAY
        }
    }
}