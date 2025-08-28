package com.example.shoppinglist

data class LocationData(
    val latitude: Double,
    val longitude: Double
)

data class GeoCodingResponse(
    val results: List<GeoCodingResult>,
    val Status: String
)

data class GeoCodingResult(
    val formated_address: String
)