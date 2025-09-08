package com.example.pokemontestbyponomarenkoigor

import com.example.pokemontestbyponomarenkoigor.data.filter.PokType
import com.example.pokemontestbyponomarenkoigor.data.main.PokEntity
import com.example.pokemontestbyponomarenkoigor.data.main.utils.NetworkUtils
import com.example.pokemontestbyponomarenkoigor.data.sorting.SortingType
import com.example.pokemontestbyponomarenkoigor.domain.filter.FilterInteractor
import com.example.pokemontestbyponomarenkoigor.domain.main.PokInteractor
import com.example.pokemontestbyponomarenkoigor.domain.sorting.SortInteractor
import com.example.pokemontestbyponomarenkoigor.presentation.mainScreen.MainViewModel
import io.mockk.Runs
import io.mockk.every
import io.mockk.just
import io.mockk.mockk
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class MainViewModelTest {
    private lateinit var pokInteractor: PokInteractor
    private lateinit var sortInteractor: SortInteractor
    private lateinit var filterInteractor: FilterInteractor
    private lateinit var networkUtils: NetworkUtils
    private lateinit var viewModel: MainViewModel
    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()
    @Before
    fun setup() {
        pokInteractor = mockk<PokInteractor>(relaxed = true)
        sortInteractor = mockk<SortInteractor>(relaxed = true)
        filterInteractor = mockk<FilterInteractor>(relaxed = true)
        networkUtils = mockk<NetworkUtils>(relaxed = true)
        every { pokInteractor.getAllPoksFromRoom() } returns flowOf(
            listOf(
                PokEntity(1, "pikachu", 35, 55, 40, "electric", "#FFCC33", null),
                PokEntity(2, "bulbasaur", 45, 49, 49, "grass", "#77CC55", null),
                PokEntity(3, "charmander", 39, 52, 43, "fire", "#FF4422", null)
            )
        )
        every { filterInteractor.getLastFilterState() } returns listOf(
            mockk<PokType>(relaxed = true).apply {
                every { typeName } returns "fire"
            }
        )
        viewModel = MainViewModel(pokInteractor, sortInteractor, filterInteractor, networkUtils)
    }

    @Test
    fun `when loadPoks is called, state is updated`() = runTest {
        viewModel.loadAllPoks()
        advanceUntilIdle()
        val state = viewModel.state.value
        assertEquals(1, state.pokList.size)
        assertEquals("charmander", state.pokList.first().name)
    }

    @Test
    fun `searchPoks sets nothingFound when no match`() = runTest {
        viewModel.filterPoks()
        advanceUntilIdle()
        viewModel.searchPoks("squirtle")
        val state = viewModel.state.value

        assertEquals(0, state.foundPoks.size)
        assertEquals(true, state.nothingFound)
    }

    @Test
    fun `filterPoks filters by type correctly`() = runTest {
        val fireType =
            mockk<com.example.pokemontestbyponomarenkoigor.data.filter.PokType>(relaxed = true).apply {
                every { typeName } returns "fire"
            }

        every { filterInteractor.getLastFilterState() } returns listOf(fireType)

        viewModel.filterPoks()

        advanceUntilIdle()

        val state = viewModel.state.value

        assertEquals(1, state.pokList.size)
        assertEquals("charmander", state.pokList.first().name)
    }

    @Test
    fun `setSortType updates lastSortState correctly`() = runTest {
        val testSortType = SortingType.NAME
        every { sortInteractor.getLastState() } returns testSortType
        viewModel.setSortType(testSortType)
        advanceUntilIdle()
        val state = viewModel.state.value
        assertEquals(testSortType, state.lastSortState)
    }

    @Test
    fun `setCurrentFilterState updates currentFilterState correctly`() = runTest {
        val testFilters = listOf(
            mockk<PokType>(relaxed = true).apply {
                every { typeName } returns "grass"
                every { color } returns "#77CC55"
            }
        )

        viewModel.setCurrentFilterState(testFilters)
        advanceUntilIdle()
        val state = viewModel.state.value
        assertEquals(testFilters.size, state.currentFilterState.size)
        assertEquals("grass", state.currentFilterState.first().typeName)
    }

    @Test
    fun `applyFilters saves filters and updates pokemon list`() = runTest {
        val testFilters = listOf(
            mockk<PokType>(relaxed = true).apply {
                every { typeName } returns "grass"
                every { color } returns "#77CC55"
            }
        )

        every { filterInteractor.setFilter(testFilters) } just Runs
        every { filterInteractor.getLastFilterState() } returns testFilters

        viewModel.setCurrentFilterState(testFilters)

        viewModel.applyFilters()

        advanceUntilIdle()

        val state = viewModel.state.value
        assertEquals(testFilters.size, state.lastFilterState.size)
        assertEquals("grass", state.lastFilterState.first().typeName)

        assertEquals(1, state.pokList.size)
        assertEquals("bulbasaur", state.pokList.first().name)
    }

}