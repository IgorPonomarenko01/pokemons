package com.example.pokemontestbyponomarenkoigor.data.main

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface PokApi {
    @GET("pokemon/{id}")
    suspend fun getPokemon(@Path("id") id: Int): PokDto

    @GET("pokemon")
    suspend fun getPokemonList(
        @Query("limit") limit: Int,
        @Query("offset") offset: Int
    ): PokemonListResponse
}

data class PokemonListResponse(
    val count: Int,
    val results: List<PokemonListItem>
)

data class PokemonListItem(
    val name: String,
    val url: String
)
