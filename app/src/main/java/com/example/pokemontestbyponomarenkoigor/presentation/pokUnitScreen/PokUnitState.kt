package com.example.pokemontestbyponomarenkoigor.presentation.pokUnitScreen

data class PokUnitState(
    val image: String? = null,
    val id: Int = 0,
    val name: String = "",
    val hp: Int = 0,
    val attack: Int = 0,
    val defence: Int = 0,
    val type: String = ""
)