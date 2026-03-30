package com.example.swapi.domain.usecases

import com.example.swapi.domain.CharacterRepository
import javax.inject.Inject

class UpdateCharactersListUseCase @Inject constructor(
    private val repository: CharacterRepository
) {

    suspend operator fun <T> invoke() = repository.updateCharactersList<T>()
}