package com.example.pokemontestbyponomarenkoigor.di

import com.example.pokemontestbyponomarenkoigor.presentation.mainScreen.MainViewModel
import com.example.pokemontestbyponomarenkoigor.presentation.pokUnitScreen.PokUnitViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val viewModelModule = module {
    viewModelOf(::MainViewModel)
    viewModelOf(::PokUnitViewModel)
}