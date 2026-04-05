package com.example.swapi.data.retrofit.models

import com.google.gson.annotations.SerializedName

data class PeopleResponse(
    val count: Int,
    val next: String?,
    val previous: String?,
    val results: List<People>
) {
    data class People(
        val name: String,
        val height: String,
        val mass: String,
        @SerializedName("hair_color")
        val hairColor: String,
        @SerializedName("skin_color")
        val skinColor: String,
        @SerializedName("eye_color")
        val eyeColor: String,
        @SerializedName("birth_year")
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
