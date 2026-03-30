package com.example.swapi.data.storage.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class Species(
    @PrimaryKey
    val id: Long,
    val name: String
)
