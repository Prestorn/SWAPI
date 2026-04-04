package com.example.swapi.data.retrofit.models

import com.google.gson.annotations.SerializedName

data class SpeciesResponse(
    val count: Int,
    val next: String?,
    val previous: String?,
    val results: List<Species>
) {
    data class Species(
        @SerializedName("average_height")
        val averageHeight: String,
        @SerializedName("average_lifespan")
        val averageLifespan: String,
        val classification: String,
        val created: String,
        val designation: String,
        val edited: String,
        @SerializedName("eye_colors")
        val eyeColors: String,
        @SerializedName("hair_colors")
        val hairColors: String,
        val homeworld: String,
        val language: String,
        val name: String,
        val people: List<String>,
        val films: List<String>,
        @SerializedName("skin_colors")
        val skinColors: String,
        val url: String
    )
}
