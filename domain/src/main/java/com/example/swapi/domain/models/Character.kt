package com.example.swapi.domain.models

data class Character(
    val id: Long,
    val name: String,
    val height: String,
    val mass: String,
    val hairColor: String,
    val skinColor: String,
    val eyeColor: String,
    val birthYear: String,
    val gender: String,
    val homeworld: String,
    val species: String,
    val films: List<Film>
) {
    class Film(val title: String, val description: String)
}
