package com.example.swapi.data.retrofit.models

data class PeopleResponse(
    val count: Int,
    val next: String?,
    val previous: String?,
    val results: List<People>
) {
    data class People(
        val name: String,
        val height: Int,
        val mass: Int,
        val hairColor: String,
        val skinColor: String,
        val eyeColor: String,
        val birthYear: String,
        val gender: String,
        val homeworld: String,
        val films: List<String>,
        val species: List<String>,
        val vehicles: List<String>,
        val starships: List<String>,
        val created: String,
        val edited: String,
        val url: String
    )
}
