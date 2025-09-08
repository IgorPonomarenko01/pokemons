package com.example.pokemontestbyponomarenkoigor.presentation.mainScreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pokemontestbyponomarenkoigor.data.filter.PokType
import com.example.pokemontestbyponomarenkoigor.data.main.NoInternetException
import com.example.pokemontestbyponomarenkoigor.data.main.ServerErrorException
import com.example.pokemontestbyponomarenkoigor.data.main.utils.NetworkUtils
import com.example.pokemontestbyponomarenkoigor.data.sorting.SortingType
import com.example.pokemontestbyponomarenkoigor.domain.filter.FilterInteractor
import com.example.pokemontestbyponomarenkoigor.domain.main.PokInteractor
import com.example.pokemontestbyponomarenkoigor.domain.sorting.SortInteractor
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MainViewModel(
    private val pokInteractor: PokInteractor,
    private val sortInteractor: SortInteractor,
    private val filterInteractor: FilterInteractor,
    private val networkUtils: NetworkUtils
) : ViewModel() {

    private val _state = MutableStateFlow(MainState())
    val state: StateFlow<MainState> = _state.asStateFlow()

    init {
        loadAllPoks()
        getLastSortState()
        getLastFilterState()
    }

    fun loadAllPoks() {
        filterPoks()
        if (!networkUtils.isInternetAvailable()) {
            _state.update { it.copy(noInternet = true, isLoading = false) }
            return
        }
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            try {
                pokInteractor.getAllPoksFromServer { loaded, total ->
                    _state.update { currentState ->
                        currentState.copy(
                            loadedPoks = loaded,
                            totalPoks = total
                        )
                    }
                }
                _state.update { it.copy(isLoading = false) }
            } catch (e: NoInternetException) {
                _state.update { it.copy(noInternet = true, isLoading = false) }
            } catch (e: ServerErrorException) {
                _state.update { it.copy(serverError = true, isLoading = false) }
            } finally {
                _state.update {
                    it.copy(
                        noInternet = false,
                        serverError = false,
                        isLoading = false
                    )
                }
            }
        }
    }

    fun searchPoks(searchText: String) {
        if (!_state.value.isLoading) {
            val filteredPoks = _state.value.pokList
            val foundPoks = filteredPoks.filter { it.name.contains(searchText, ignoreCase = true) }
            _state.update { currentState ->
                currentState.copy(
                    nothingFound = foundPoks.isEmpty(),
                    foundPoks = foundPoks
                )
            }
        }
    }

    fun filterPoks() {
        viewModelScope.launch {
            pokInteractor.getAllPoksFromRoom()
                .map { poks ->
                    val filteredByType = if (_state.value.lastFilterState.isEmpty()) {
                        poks
                    } else {
                        poks.filter { pokemon ->
                            _state.value.lastFilterState.any { filterType ->
                                pokemon.type.equals(filterType.typeName, ignoreCase = true)
                            }
                        }
                    }
                    filteredByType
                }
                .collect { filteredPoks ->
                    _state.update { currentState ->
                        currentState.copy(
                            nothingFound = !_state.value.isLoading && filteredPoks.isEmpty(),
                            pokList = filteredPoks
                        )
                    }
                }
        }
    }

    private fun getLastSortState() {
        val lastState = sortInteractor.getLastState()
        _state.update { currentState ->
            currentState.copy(
                lastSortState = lastState
            )
        }
    }

    fun setSortType(sortingType: SortingType) {
        sortInteractor.setSorting(sortingType)
        getLastSortState()
    }

    private fun getLastFilterState() {
        val lastFilterState = filterInteractor.getLastFilterState()
        _state.update { currentState ->
            currentState.copy(
                currentFilterState = lastFilterState,
                lastFilterState = lastFilterState
            )
        }
    }

    fun setCurrentFilterState(currentSelectedFilters: List<PokType>) {
        _state.update { currentState ->
            currentState.copy(
                currentFilterState = currentSelectedFilters
            )
        }
    }

    fun applyFilters() {
        val selectedFilters = _state.value.currentFilterState
        filterInteractor.setFilter(selectedFilters)
        getLastFilterState()
        filterPoks()
    }
}
