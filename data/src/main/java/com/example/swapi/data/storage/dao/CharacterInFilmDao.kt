package com.example.swapi.data.storage.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.swapi.data.storage.entities.CharacterInFilm
import com.example.swapi.data.storage.entities.Film
import kotlinx.coroutines.flow.Flow

@Dao
interface CharacterInFilmDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertCharacterInFilm(characterInFilm: List<CharacterInFilm>)

    @Query("SELECT films.id, films.title, films.description FROM " +
            "films INNER JOIN character_in_film ON films.id = character_in_film.film_id " +
            "WHERE character_in_film.character_id = :id")
    suspend fun getAllFilmsWithCharacterById(id: Long): Flow<List<Film>>
}