package com.example.swapi.data.storage.dao

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import com.example.swapi.data.storage.entities.Species
import kotlinx.coroutines.flow.Flow

@Dao
interface SpeciesDao {

    @Upsert
    suspend fun upsertSpecies(species: List<Species>)

    @Query("SELECT * FROM species WHERE id = (SELECT species_id FROM characters WHERE id = :characterId)")
    fun getSpeciesByCharacterId(characterId: Long): Flow<Species?>
}