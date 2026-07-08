package com.example.myrrawidget.weather

import androidx.compose.ui.graphics.Color
import com.example.myrrawidget.R

object BackgroundMapper {

    fun getStyle(background: WeatherBackground): BackgroundStyle {

        return when (background) {

            WeatherBackground.FREEZING_DAY ->
                BackgroundStyle(
                    drawable = R.drawable.freezing,
                    textColor = Color.White
                )

            WeatherBackground.COLD_DAY ->
                BackgroundStyle(
                    drawable = R.drawable.cold,
                    textColor = Color.White
                )

            WeatherBackground.COOL_DAY ->
                    BackgroundStyle(
                        drawable = R.drawable.cool,
                        textColor = Color.Black
                    )

            WeatherBackground.SPRING_DAY ->
                    BackgroundStyle(
                        drawable = R.drawable.spring,
                        textColor = Color.Black
                    )

            WeatherBackground.BEACH_DAY ->
                    BackgroundStyle(
                        drawable = R.drawable.beach,
                        textColor = Color.Black
                    )

            WeatherBackground.WARM_DAY ->
                    BackgroundStyle(
                        drawable = R.drawable.warm,
                        textColor = Color.Black
                    )

            WeatherBackground.HOT_DAY ->
                    BackgroundStyle(
                        drawable = R.drawable.hot,
                        textColor = Color.Black
                    )

            WeatherBackground.RAIN ->
                    BackgroundStyle(
                        drawable = R.drawable.rain,
                        textColor = Color.White
                    )

            WeatherBackground.THUNDERSTORM ->
                    BackgroundStyle(
                        drawable = R.drawable.thunder,
                        textColor = Color.White
                    )
        }
    }
}