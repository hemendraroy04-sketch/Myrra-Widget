package com.example.myrrawidget.widget

import android.content.Context
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.provideContent
import androidx.glance.layout.Box
import androidx.glance.layout.fillMaxSize
import com.example.myrrawidget.R
import androidx.glance.text.Text
import androidx.glance.Image
import androidx.glance.ImageProvider
import androidx.glance.layout.ContentScale
import androidx.glance.layout.Alignment
import androidx.glance.layout.Column
import androidx.glance.layout.fillMaxHeight
import androidx.glance.layout.padding
import androidx.glance.text.FontWeight
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.Box
import androidx.glance.layout.Column
import androidx.glance.text.Text
import com.example.myrrawidget.data.WeatherCache

class MyrraWidget : GlanceAppWidget() {

    override suspend fun provideGlance(
        context: Context,
        id: GlanceId
    ) {
        provideContent {

            Box(
                modifier = GlanceModifier.fillMaxSize()
            ) {

                Image(
                    provider = ImageProvider(R.drawable.hot),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = GlanceModifier.fillMaxSize()
                )
                val weather = WeatherCache.get()
                Box(
                    modifier = GlanceModifier.fillMaxSize(),
                    contentAlignment = Alignment.CenterEnd
                ) {

                    Column(
                        modifier = GlanceModifier.padding(end = 16.dp)
                    ) {

                        Text(
                            text = weather?.temperature?.toInt()?.let { "$it°" } ?: "--°",
                            style = TextStyle(
                                fontWeight = FontWeight.Bold
                            )
                        )

                        Text(
                            text = weather?.city ?: "Loading..."
                        )

                        Text(
                            text = weather?.condition ?: ""
                        )
                    }

                }
            }

        }
    }
}