package com.example.pokemontestbyponomarenkoigor.domain.sorting

import com.example.pokemontestbyponomarenkoigor.data.sorting.SortingType

interface SortRepository {
    fun setSorting(sortingType: SortingType)
    fun getLastState(): SortingType
}