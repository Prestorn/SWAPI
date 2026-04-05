package com.example.swapi.data.storage

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.swapi.data.storage.dao.CharacterDao
import com.example.swapi.data.storage.dao.CharacterInFilmDao
import com.example.swapi.data.storage.dao.FilmDao
import com.example.swapi.data.storage.dao.PlanetDao
import com.example.swapi.data.storage.dao.SpeciesDao
import com.example.swapi.data.storage.entities.Character
import com.example.swapi.data.storage.entities.CharacterInFilm
import com.example.swapi.data.storage.entities.Film
import com.example.swapi.data.storage.entities.Planet
import com.example.swapi.data.storage.entities.Species

@Database(
    entities = [
        Character::class,
        Film::class,
        CharacterInFilm::class,
        Species::class,
        Planet::class
    ],
    version = 2,
    exportSchema = false
)
abstract class AppDb : RoomDatabase() {
    abstract fun characterDao(): CharacterDao
    abstract fun filmDao(): FilmDao
    abstract fun characterInFilmDao(): CharacterInFilmDao
    abstract fun speciesDao(): SpeciesDao
    abstract fun planetDao(): PlanetDao

    companion object {
        @Volatile
        private var INSTANCE: AppDb? = null

        fun getDataBase(context: Context): AppDb {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context = context,
                    klass = AppDb::class.java,
                    name = "swapi_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}