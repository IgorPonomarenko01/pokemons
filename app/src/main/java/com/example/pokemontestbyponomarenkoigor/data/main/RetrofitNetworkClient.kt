package com.example.pokemontestbyponomarenkoigor.data.main

import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import okio.IOException

class RetrofitNetworkClient(
    private val pokApi: PokApi
) : NetworkClient {

    override suspend fun getTotalCount(): Int {

        return try {
            pokApi.getPokemonList(limit = 1, offset = 0).count
        } catch (e: IOException) {
            throw NoInternetException()
        } catch (e: Exception) {
            throw ServerErrorException()
        }
    }

    override suspend fun fetchPoksPage(limit: Int, offset: Int): List<PokEntity> {

        return try {
            val page = pokApi.getPokemonList(limit = limit, offset = offset)
            val detailsList = coroutineScope {
                page.results.map { item ->
                    async {
                        try {
                            val pokemonId = item.url.trimEnd('/').substringAfterLast('/').toInt()
                            val dtoDetails = pokApi.getPokemon(pokemonId)

                            val hp = dtoDetails.stats.find { it.stat.name == "hp" }?.base_stat ?: 0
                            val attack =
                                dtoDetails.stats.find { it.stat.name == "attack" }?.base_stat ?: 0
                            val defence =
                                dtoDetails.stats.find { it.stat.name == "defense" }?.base_stat ?: 0
                            val type = dtoDetails.types.firstOrNull()?.type?.name ?: "unknown"
                            val color = getColorForType(type)
                            val image = dtoDetails.sprites.other?.official_artwork?.front_default
                                ?: dtoDetails.sprites.front_default

                            PokEntity(
                                id = dtoDetails.id,
                                name = dtoDetails.name,
                                hp = hp,
                                attack = attack,
                                defence = defence,
                                type = type,
                                color = color,
                                image = image
                            )
                        } catch (e: Exception) {
                            null
                        }
                    }
                }.awaitAll()
            }.filterNotNull()
            detailsList
        } catch (e: IOException) {
            throw NoInternetException()
        } catch (e: Exception) {
            throw ServerErrorException()
        }
    }

    private fun getColorForType(type: String): String {
        return when (type) {
            "fire" -> "#FF4422"
            "water" -> "#3399FF"
            "electric" -> "#FFCC33"
            "grass" -> "#77CC55"
            "ice" -> "#66CCFF"
            "fighting" -> "#BB5544"
            "poison" -> "#AA5599"
            "ground" -> "#DDBB55"
            "flying" -> "#8899FF"
            "psychic" -> "#FF5599"
            "bug" -> "#AABB22"
            "rock" -> "#BBAA66"
            "ghost" -> "#6666BB"
            "dragon" -> "#7766EE"
            "dark" -> "#775544"
            "steel" -> "#AAAABB"
            "fairy" -> "#EE99EE"
            else -> "#AAAAAA"
        }
    }
}