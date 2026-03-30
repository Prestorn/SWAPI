package com.example.swapi.domain.usecases

import com.example.swapi.domain.CharacterRepository
import javax.inject.Inject

class GetCharactersListUseCase @Inject constructor(
    private val repository: CharacterRepository
) {
    suspend operator fun invoke() = repository.getCharactersList()
}