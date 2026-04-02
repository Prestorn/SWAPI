package com.example.swapi.data.storage.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.example.swapi.data.storage.entities.Species

@Dao
interface SpeciesDao {

    @Upsert
    suspend fun upsertSpecies(species: List<Species>)

    @Query("SELECT * FROM species WHERE id = :id")
    suspend fun getSpeciesById(id: Long): Species?
}