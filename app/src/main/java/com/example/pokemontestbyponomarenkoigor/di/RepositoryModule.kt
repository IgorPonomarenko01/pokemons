package com.example.pokemontestbyponomarenkoigor.di

import com.example.pokemontestbyponomarenkoigor.data.filter.FilterRepositoryImpl
import com.example.pokemontestbyponomarenkoigor.data.main.PokRepositoryImpl
import com.example.pokemontestbyponomarenkoigor.data.sorting.SortingRepositoryImpl
import com.example.pokemontestbyponomarenkoigor.domain.filter.FilterRepository
import com.example.pokemontestbyponomarenkoigor.domain.main.PokRepository
import com.example.pokemontestbyponomarenkoigor.domain.sorting.SortRepository
import org.koin.dsl.module

val repositoryModule = module {
    single<PokRepository> {
        PokRepositoryImpl(
            pokDao = get(),
            networkClient = get()
        )
    }
    single<SortRepository> {
        SortingRepositoryImpl(
            prefs = get()
        )
    }
    single<FilterRepository> {
        FilterRepositoryImpl(
            prefs = get(),
            gson = get()
        )
    }
}