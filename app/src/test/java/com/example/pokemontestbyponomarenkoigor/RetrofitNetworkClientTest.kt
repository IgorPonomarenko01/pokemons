package com.example.pokemontestbyponomarenkoigor

import com.example.pokemontestbyponomarenkoigor.data.main.PokApi
import com.example.pokemontestbyponomarenkoigor.data.main.PokDto
import com.example.pokemontestbyponomarenkoigor.data.main.PokemonListItem
import com.example.pokemontestbyponomarenkoigor.data.main.PokemonListResponse
import com.example.pokemontestbyponomarenkoigor.data.main.RetrofitNetworkClient
import io.mockk.coEvery
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class RetrofitNetworkClientTest {
    private lateinit var pokApi: PokApi
    private lateinit var networkClient: RetrofitNetworkClient

    @Before
    fun setUp() {
        pokApi = mockk()
        networkClient = RetrofitNetworkClient(pokApi)
    }

    @Test
    fun `getTotalCount returns count from api`() = runBlocking {
        val expectedCount = 100
        val response = mockk<PokemonListResponse>()
        every { response.count } returns expectedCount
        coEvery { pokApi.getPokemonList(limit = 1, offset = 0) } returns response

        val result = networkClient.getTotalCount()

        assertEquals(expectedCount, result)
    }
    @Test
    fun `fetchPoksPage handles missing stats`() = runBlocking {
        val pokemonListResponse = mockk<PokemonListResponse>()
        val pokemonListItem = mockk<PokemonListItem>()

        every { pokemonListResponse.results } returns listOf(pokemonListItem)
        every { pokemonListItem.url } returns "https://pokeapi.co/api/v2/pokemon/1/"

        coEvery { pokApi.getPokemonList(limit = 10, offset = 0) } returns pokemonListResponse

        val pokDto = mockk<PokDto>(relaxed = true) {
            every { id } returns 1
            every { name } returns "missingno"
            every { stats } returns emptyList()
            every { types } returns emptyList()
            every { sprites } returns mockk(relaxed = true) {
                every { front_default } returns ""
                every { other } returns null
            }
        }

        coEvery { pokApi.getPokemon(1) } returns pokDto

        val result = networkClient.fetchPoksPage(10, 0)

        assertEquals(1, result.size)
        assertEquals(0, result[0].hp)
        assertEquals(0, result[0].attack)
        assertEquals(0, result[0].defence)
        assertEquals("unknown", result[0].type)
    }
}



