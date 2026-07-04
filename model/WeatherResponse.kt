package com.example.weatherassignment.model

import com.example.weatherassignment.model.Weather
import com.example.weatherassignment.model.Main
import com.example.weatherassignment.model.Wind
import com.example.weatherassignment.model.Sys


data class WeatherResponse(

    val name: String,

    val main: Main,

    val weather: List<Weather>,

    val wind: Wind,

    val sys: Sys

)
