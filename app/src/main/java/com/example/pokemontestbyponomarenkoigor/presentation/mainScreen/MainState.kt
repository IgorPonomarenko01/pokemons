package com.example.pokemontestbyponomarenkoigor.presentation.mainScreen

import com.example.pokemontestbyponomarenkoigor.data.filter.PokType
import com.example.pokemontestbyponomarenkoigor.data.main.PokEntity
import com.example.pokemontestbyponomarenkoigor.data.sorting.SortingType

data class MainState(
    val pokList: List<PokEntity> = emptyList(),
    val foundPoks: List<PokEntity> = emptyList(),
    val lastSortState: SortingType = SortingType.NUMBER,
    val currentFilterState: List<PokType> = emptyList(),
    val lastFilterState: List<PokType> = emptyList(),
    val isLoading: Boolean = false,
    val loadedPoks: Int = 0,
    val totalPoks: Int = 0,
    val noInternet: Boolean = false,
    val serverError: Boolean = false,
    val nothingFound: Boolean = false
)