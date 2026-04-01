package com.example.swapi.data.storage.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.example.swapi.data.storage.entities.Planet

@Dao
interface PlanetDao {

    @Upsert
    suspend fun upsertPlanets(planets: List<Planet>)

    @Query("SELECT * FROM planets WHERE id = :id")
    suspend fun getPlanetById(id: Long): Planet?
}