package com.example.swapi.data.retrofit.models

data class SpeciesResponse(
    val averageHeight: String,
    val averageLifespan: String,
    val classification: String,
    val created: String,
    val designation: String,
    val edited: String,
    val eyeColors: String,
    val hairColors: String,
    val homeworld: String,
    val language: String,
    val name: String,
    val people: List<String>,
    val films: List<String>,
    val skinColors: String,
    val url: String
)
