package com.example.swapi.data

import com.example.swapi.data.retrofit.RemoteDataSource
import com.example.swapi.data.retrofit.utils.BaseApiResponse
import com.example.swapi.data.storage.AppDb
import com.example.swapi.domain.CharacterRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import com.example.swapi.domain.models.Character as DomainCharacter

class CharacterRepositoryImpl @Inject constructor(
    private val localDataSource: AppDb,
    private val remoteDataSource: RemoteDataSource
) : BaseApiResponse(), CharacterRepository {

    override suspend fun getCharactersList(): Flow<List<DomainCharacter>> =
        localDataSource.characterDao().getAllCharacters().map { list ->
            list.map { character ->
                DomainCharacter(
                    id = character.id,
                    name = character.name,
                    height = character.height,
                    mass = character.mass,
                    hairColor = character.hairColor,
                    skinColor = "",
                    eyeColor = character.eyeColor,
                    birthYear = "",
                    gender = "",
                    homeworld = "",
                    films = emptyList()
                )
            }
        }

    override suspend fun <T> updateCharactersList(): T {
        TODO("Not yet implemented")
    }

    override suspend fun getCharacterDetails(id: Long): Flow<DomainCharacter> {
        TODO("Not yet implemented")
    }

}