package com.example.swapi.data.retrofit.models

data class FilmResponse(
    val count: Int,
    val next: String?,
    val previous: String?,
    val results: List<Film>
) {
     data class Film(
        val characters: List<String>,
        val created: String,
        val director: String,
        val edited: String,
        val episodeId: Long,
        val openingCrawl: String,
        val planets: List<String>,
        val producer: String,
        val releaseDate: String,
        val species: List<String>,
        val starships: List<String>,
        val title: String,
        val url: String,
        val vehicles: List<String>
    )
}
