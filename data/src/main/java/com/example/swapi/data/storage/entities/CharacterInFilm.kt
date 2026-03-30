package com.example.swapi.data.storage.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index

@Entity(
    tableName = "character_in_film",
    primaryKeys = ["character_id", "film_id"],
    foreignKeys = [
        ForeignKey(
            entity = Character::class,
            parentColumns = ["id"],
            childColumns = ["character_id"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = Film::class,
            parentColumns = ["id"],
            childColumns = ["film_id"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [
        Index("character_id"),
        Index("film_id")
    ]
)
data class CharacterInFilm(
    @ColumnInfo(name = "character_id")
    val characterId: Long,
    @ColumnInfo(name = "film_id")
    val filmId: Long
)
