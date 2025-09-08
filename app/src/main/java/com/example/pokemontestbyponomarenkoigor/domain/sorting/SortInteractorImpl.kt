package com.example.pokemontestbyponomarenkoigor.domain.sorting

import com.example.pokemontestbyponomarenkoigor.data.sorting.SortingType

class SortInteractorImpl(
    private val sortRepository: SortRepository
): SortInteractor {
   override fun setSorting(sortingType: SortingType) {
        sortRepository.setSorting(sortingType)
    }

    override fun getLastState(): SortingType {
        return sortRepository.getLastState()
    }
}