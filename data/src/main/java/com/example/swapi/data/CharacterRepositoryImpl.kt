package com.example.swapi.data

import com.example.swapi.data.retrofit.RemoteDataSource
import com.example.swapi.data.retrofit.utils.BaseApiResponse
import com.example.swapi.data.storage.AppDb
import com.example.swapi.domain.CharacterRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class CharacterRepositoryImpl @Inject constructor(
    private val localDataSource: AppDb,
    private val remoteDataSource: RemoteDataSource
) : BaseApiResponse(), CharacterRepository {

    override suspend fun getCharactersList(): Flow<List<Character>> {
        TODO("Not yet implemented")
    }

    override suspend fun <T> updateCharactersList(): T {
        TODO("Not yet implemented")
    }

    override suspend fun getCharacterDetails(id: Long): Flow<Character> {
        TODO("Not yet implemented")
    }

}