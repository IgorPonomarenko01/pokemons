package com.example.pokemontestbyponomarenkoigor.domain.main

import com.example.pokemontestbyponomarenkoigor.data.main.PokEntity
import kotlinx.coroutines.flow.Flow

class PokInteractorImpl(
    private val pokRepository: PokRepository
) : PokInteractor {
    override fun getAllPoksFromRoom(): Flow<List<PokEntity>> {
        return pokRepository.getAllPoksFromRoom()
    }

    override suspend fun getAllPoksFromServer(onProgress: (loaded: Int, total: Int) -> Unit) {
        pokRepository.getAllPoksFromServer(onProgress)
    }

    override suspend fun getPokById(pokId: Int): PokEntity {
        return pokRepository.getPokById(pokId)
    }
}