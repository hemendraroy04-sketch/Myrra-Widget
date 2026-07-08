package com.example.myrrawidget

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myrrawidget.ui.theme.MyrraWidgetTheme
import com.example.myrrawidget.viewmodel.WeatherViewModel
import android.Manifest
import android.content.pm.PackageManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.myrrawidget.model.WeatherUiModel
import com.example.myrrawidget.ui.components.WeatherInfo
import com.example.myrrawidget.ui.components.WidgetCard
import com.example.myrrawidget.utils.LocationHelper
import com.example.myrrawidget.weather.BackgroundMapper
import com.example.myrrawidget.weather.BackgroundSelector

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            MyrraWidgetTheme {
                WeatherScreen()
            }
        }
    }
}

@Composable
fun WeatherScreen(
    viewModel: WeatherViewModel = viewModel()
) {
    val context = LocalContext.current
    val weather by viewModel.weather.collectAsState()

    val locationHelper = remember {
        LocationHelper(context)
    }

    val permissionLauncher =
        rememberLauncherForActivityResult(
            contract = ActivityResultContracts.RequestPermission()
        ) { granted ->

            if (granted) {
                locationHelper.getCurrentLocation { lat, lon ->
                    viewModel.loadWeather("$lat,$lon")
                }
            }
        }

    LaunchedEffect(Unit) {

        when {

            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED -> {

                locationHelper.getCurrentLocation { lat, lon ->
                    viewModel.loadWeather("$lat,$lon")
                }
            }

            else -> {
                permissionLauncher.launch(
                    Manifest.permission.ACCESS_FINE_LOCATION
                )
            }
        }
    }

    if (weather == null) {

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text("Loading weather...")
        }

    } else {

        val weatherUi = WeatherUiModel(
            city = weather!!.location.name,
            temperature = weather!!.current.temp_c,
            condition = weather!!.current.condition.text,
            conditionCode = weather!!.current.condition.code,
            isDay = weather!!.current.is_day == 1,
            localTime = weather!!.location.localtime
        )

        val background = BackgroundSelector.select(weatherUi)
        val style = BackgroundMapper.getStyle(background)

        WidgetCard(
            modifier = Modifier.fillMaxSize(),
            background = style.drawable
        ) {

            Box(
                modifier = Modifier.fillMaxSize()
            ) {

                WeatherInfo(
                    city = weatherUi.city,
                    temperature = "${weatherUi.temperature.toInt()}°",
                    condition = weatherUi.condition,
                    textColor = style.textColor,
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .padding(end = 24.dp)
                )
            }
        }
    }
}