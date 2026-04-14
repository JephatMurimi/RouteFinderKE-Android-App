package com.example.routefinderke

import java.io.Serializable

data class Route(
    val routeNumber: String,
    val startPoint: String,
    val destination: String,
    val stops: List<String>,
    val fareRange: String
) : Serializable