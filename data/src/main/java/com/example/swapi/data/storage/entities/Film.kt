package com.example.swapi.data.storage.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "films")
data class Film(
    @PrimaryKey
    val id: Long,
    val title: String,
    val description: String
)
