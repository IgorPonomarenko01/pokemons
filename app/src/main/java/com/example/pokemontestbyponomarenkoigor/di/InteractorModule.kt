package com.example.pokemontestbyponomarenkoigor.di

import com.example.pokemontestbyponomarenkoigor.domain.filter.FilterInteractor
import com.example.pokemontestbyponomarenkoigor.domain.filter.FilterInteractorImpl
import com.example.pokemontestbyponomarenkoigor.domain.main.PokInteractor
import com.example.pokemontestbyponomarenkoigor.domain.main.PokInteractorImpl
import com.example.pokemontestbyponomarenkoigor.domain.sorting.SortInteractor
import com.example.pokemontestbyponomarenkoigor.domain.sorting.SortInteractorImpl
import org.koin.dsl.module

val interactorModule = module {
    single<PokInteractor> {
        PokInteractorImpl(pokRepository = get())
    }
    single<SortInteractor> {
        SortInteractorImpl(sortRepository = get())
    }
    single<FilterInteractor> {
        FilterInteractorImpl(filterRepository = get())
    }
}