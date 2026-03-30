package com.example.swapi.domain.usecases

import com.example.swapi.domain.CharacterRepository

class GetCharactersListUseCase(
    private val repository: CharacterRepository
) {
    suspend operator fun invoke() = repository.getCharactersList()
}