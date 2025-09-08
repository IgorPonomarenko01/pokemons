package com.example.pokemontestbyponomarenkoigor.data.main

interface NetworkClient {
    suspend fun getTotalCount(): Int
    suspend fun fetchPoksPage(limit: Int, offset: Int): List<PokEntity>
}