package com.example.pokemontestbyponomarenkoigor.data.main

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "pokemons")
data class PokEntity(
    @PrimaryKey
    val id: Int,
    val name: String,
    val hp: Int,
    val attack: Int,
    val defence: Int,
    val type: String,
    val color: String,
    val image: String?
)