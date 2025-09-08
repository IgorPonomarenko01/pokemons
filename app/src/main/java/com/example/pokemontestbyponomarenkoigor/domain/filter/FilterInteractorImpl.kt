package com.example.pokemontestbyponomarenkoigor.domain.filter

import com.example.pokemontestbyponomarenkoigor.data.filter.PokType

class FilterInteractorImpl(
    private val filterRepository: FilterRepository
) : FilterInteractor {
    override fun getLastFilterState(): List<PokType> {
        return filterRepository.getLastFilterState()
    }

    override fun setFilter(pokTypes: List<PokType>) {
        filterRepository.setFilter(pokTypes)
    }
}