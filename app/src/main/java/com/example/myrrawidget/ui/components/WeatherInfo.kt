package com.example.myrrawidget.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

@Composable
fun WeatherInfo(
    city: String,
    temperature: String,
    condition: String,
    textColor: Color,
    modifier: Modifier = Modifier
) {

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.End,
        verticalArrangement = Arrangement.Center
    ) {

        Text(
            text = temperature,
            style = MaterialTheme.typography.displayLarge,
            color = textColor
        )

        Text(
            text = city,
            style = MaterialTheme.typography.headlineSmall,
            color = textColor
        )

        Text(
            text = condition,
            style = MaterialTheme.typography.titleMedium,
            color = textColor.copy(alpha = 0.85f)
        )
    }
}