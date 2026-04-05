package com.example.swapi.presentation.ui.utils

const val CHARACTER_ID = "characterId"
sealed class Routes(val route: String) {
    object CharactersList : Routes("characters_list")
    object CharacterDetails : Routes("character_details/{$CHARACTER_ID}") {
        fun createRoute(characterId: Long) = "character_details/$characterId"
    }
}