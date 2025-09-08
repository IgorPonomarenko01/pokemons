package com.example.pokemontestbyponomarenkoigor.domain.filter

import com.example.pokemontestbyponomarenkoigor.data.filter.PokType

interface FilterRepository {
    fun setFilter(pokTypes: List<PokType>)
    fun getLastFilterState(): List<PokType>
}