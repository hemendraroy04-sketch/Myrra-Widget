package com.example.myrrawidget.data

import android.content.Context
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.doublePreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore

private val Context.dataStore by preferencesDataStore("weather")

object WeatherPreferences {

    val CITY = stringPreferencesKey("city")

    val TEMP = doublePreferencesKey("temp")

    val CONDITION = stringPreferencesKey("condition")

    val CONDITION_CODE = intPreferencesKey("condition_code")

    val IS_DAY = booleanPreferencesKey("is_day")

    val LOCAL_TIME = stringPreferencesKey("local_time")
}