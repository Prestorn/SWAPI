package com.example.swapi.data.storage.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.example.swapi.data.storage.entities.Planet
import kotlinx.coroutines.flow.Flow

@Dao
interface PlanetDao {

    @Upsert
    suspend fun upsertPlanets(planets: List<Planet>)

    @Query("SELECT * FROM planets WHERE id = (SELECT homeworldId FROM characters WHERE id = :characterId)")
    fun getPlanetByCharacterId(characterId: Long): Flow<Planet>
}