package com.example.swapi.domain.usecases

import com.example.swapi.domain.CharacterRepository
import javax.inject.Inject

class UpdateDataUseCase @Inject constructor(
    private val repository: CharacterRepository
) {

    suspend operator fun <T> invoke() = repository.updateData<T>()
}