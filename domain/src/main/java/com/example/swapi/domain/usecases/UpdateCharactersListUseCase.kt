package com.example.swapi.domain.usecases

import com.example.swapi.domain.CharacterRepository

class UpdateCharactersListUseCase(private val repository: CharacterRepository) {

    suspend operator fun <T> invoke() = repository.updateCharactersList<T>()
}