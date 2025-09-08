package com.example.pokemontestbyponomarenkoigor.domain.main

import com.example.pokemontestbyponomarenkoigor.data.main.PokEntity
import kotlinx.coroutines.flow.Flow

interface PokInteractor {
    suspend fun getAllPoksFromServer(onProgress: (loaded: Int, total: Int) -> Unit)
    fun getAllPoksFromRoom(): Flow<List<PokEntity>>
    suspend fun getPokById(pokId: Int): PokEntity
}