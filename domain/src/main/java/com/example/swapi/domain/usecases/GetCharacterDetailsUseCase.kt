package com.example.swapi.domain.usecases

import com.example.swapi.domain.CharacterRepository
import javax.inject.Inject

class GetCharacterDetailsUseCase @Inject constructor (
    private val repository: CharacterRepository
) {
    operator fun invoke(id: Long) = repository.getCharacterDetails(id)
}