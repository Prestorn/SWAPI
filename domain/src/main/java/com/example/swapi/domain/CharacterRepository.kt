package com.example.swapi.domain

import com.example.swapi.domain.models.Character
import kotlinx.coroutines.flow.Flow


interface CharacterRepository {

    suspend fun getCharactersList(): Flow<List<Character>>

    suspend fun <T> updateData(): T

    suspend fun getCharacterDetails(id: Long): Flow<Character>
}