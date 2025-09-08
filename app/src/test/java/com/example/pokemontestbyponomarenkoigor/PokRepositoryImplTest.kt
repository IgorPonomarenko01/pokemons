package com.example.pokemontestbyponomarenkoigor

import com.example.pokemontestbyponomarenkoigor.data.main.NetworkClient
import com.example.pokemontestbyponomarenkoigor.data.main.PokDao
import com.example.pokemontestbyponomarenkoigor.data.main.PokEntity
import com.example.pokemontestbyponomarenkoigor.data.main.PokRepositoryImpl
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import io.mockk.slot
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class PokRepositoryImplTest {
    private lateinit var pokDao: PokDao
    private lateinit var networkClient: NetworkClient
    private lateinit var repository: PokRepositoryImpl

    @Before
    fun setUp() {
        pokDao = mockk(relaxed = true)
        networkClient = mockk(relaxed = true)
        repository = PokRepositoryImpl(pokDao, networkClient)
    }

    @Test
    fun `getAllPoksFromRoom should return flow from dao`() = runBlocking {
        val expectedPoks = listOf(
            PokEntity(1, "pikachu", 35, 55, 40, "electric", "#FFCC33", "image_url"),
            PokEntity(2, "bulbasaur", 45, 49, 49, "grass", "#77CC55", "image_url")
        )
        every { pokDao.getAllPoks() } returns flowOf(expectedPoks)

        val resultFlow = repository.getAllPoksFromRoom()

        val result = resultFlow.first()
        assertEquals(expectedPoks, result)
        coVerify { pokDao.getAllPoks() }
    }

    @Test
    fun `getPokById should return pokemon from dao`() = runBlocking {
        val expectedPok = PokEntity(1, "pikachu", 35, 55, 40, "electric", "#FFCC33", "image_url")
        coEvery { pokDao.getPokById(1) } returns expectedPok

        val result = repository.getPokById(1)

        assertEquals(expectedPok, result)
        coVerify { pokDao.getPokById(1) }
    }

    @Test
    fun `getAllPoksFromServer should delete all and insert paginated data`() = runBlocking {
        val totalCount = 25
        coEvery { networkClient.getTotalCount() } returns totalCount
        coEvery { networkClient.fetchPoksPage(any(), any()) } returnsMany listOf(
            listOf(
                PokEntity(1, "pikachu", 35, 55, 40, "electric", "#FFCC33", "image_url"),
                PokEntity(2, "bulbasaur", 45, 49, 49, "grass", "#77CC55", "image_url")
            ),
            listOf(
                PokEntity(3, "charmander", 39, 52, 43, "fire", "#FF4422", "image_url"),
                PokEntity(4, "squirtle", 44, 48, 65, "water", "#3399FF", "image_url")
            ),
            emptyList()
        )
        val progressSlot = slot<Pair<Int, Int>>()

        repository.getAllPoksFromServer { loaded, total ->
            progressSlot.captured = loaded to total
        }

        coVerify {
            pokDao.deleteAllPokemons()
            networkClient.getTotalCount()
        }

        coVerify { pokDao.insertAll(any()) }

        assertTrue(progressSlot.isCaptured)
    }

    @Test
    fun `getAllPoksFromServer should handle zero total count`() = runBlocking {
        coEvery { networkClient.getTotalCount() } returns 0

        repository.getAllPoksFromServer { _, _ -> }

        coVerify {
            pokDao.deleteAllPokemons()
        }
        coVerify(exactly = 0) { networkClient.fetchPoksPage(any(), any()) }
    }

    @Test
    fun `getAllPoksFromServer should handle empty pages`() = runBlocking {
        coEvery { networkClient.getTotalCount() } returns 10
        coEvery { networkClient.fetchPoksPage(any(), any()) } returns emptyList()

        repository.getAllPoksFromServer { _, _ -> }

        coVerify {
            pokDao.deleteAllPokemons()
            networkClient.fetchPoksPage(10, 0)
        }
    }
}
