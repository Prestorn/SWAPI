package com.example.swapi.data.storage.dao

import androidx.room.Dao
import androidx.room.Upsert
import com.example.swapi.data.storage.entities.Film

@Dao
interface FilmDao {

    @Upsert
    suspend fun upsertFilms(films: List<Film>)
}