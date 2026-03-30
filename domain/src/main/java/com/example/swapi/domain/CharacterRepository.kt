package com.example.swapi.domain

import kotlinx.coroutines.flow.Flow


interface CharacterRepository {

    suspend fun getCharactersList(): Flow<List<Character>>

    suspend fun <T> updateCharactersList(): T

    suspend fun getCharacterDetails(id: Long): Flow<Character>
}