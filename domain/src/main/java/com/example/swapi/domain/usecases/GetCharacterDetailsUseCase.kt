package com.example.swapi.domain.usecases

import com.example.swapi.domain.CharacterRepository

class GetCharacterDetailsUseCase (
    private val repository: CharacterRepository
) {
    suspend operator fun invoke(id: Long) = repository.getCharacterDetails(id)
}