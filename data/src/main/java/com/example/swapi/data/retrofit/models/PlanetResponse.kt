package com.example.swapi.data.retrofit.models

import com.google.gson.annotations.SerializedName

data class PlanetResponse(
    val count: Int,
    val next: String?,
    val previous: String?,
    val results: List<Planet>
) {
    data class Planet(
        val climate: String,
        val created: String,
        val diameter: String,
        val edited: String,
        val films: List<String>,
        val gravity: String,
        val name: String,
        @SerializedName("orbital_period")
        val orbitalPeriod: String,
        val population: String,
        val residents: List<String>,
        @SerializedName("rotation_period")
        val rotationPeriod: String,
        @SerializedName("surface_water")
        val surfaceWater: String,
        val terrain: String,
        val url: String
    )
}
