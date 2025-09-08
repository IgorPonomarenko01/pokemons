package com.example.pokemontestbyponomarenkoigor.presentation.mainScreen

import androidx.compose.foundation.gestures.detectVerticalDragGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.pulltorefresh.pullToRefresh
import androidx.compose.material3.pulltorefresh.rememberPullToRefreshState
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.navigation.NavController
import com.example.pokemontestbyponomarenkoigor.R
import com.example.pokemontestbyponomarenkoigor.presentation.Dimens
import com.example.pokemontestbyponomarenkoigor.presentation.filterScreen.FilterScreen
import com.example.pokemontestbyponomarenkoigor.presentation.filterScreen.components.SheetDragHandle
import com.example.pokemontestbyponomarenkoigor.presentation.mainScreen.components.ErrorStates
import com.example.pokemontestbyponomarenkoigor.presentation.mainScreen.components.LoadingState
import com.example.pokemontestbyponomarenkoigor.presentation.mainScreen.components.NothingFoundState
import com.example.pokemontestbyponomarenkoigor.presentation.mainScreen.components.PokGrid
import com.example.pokemontestbyponomarenkoigor.presentation.mainScreen.components.SearchAndFilterRow
import kotlinx.coroutines.launch
import org.koin.androidx.compose.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(navController: NavController) {

    val viewModel: MainViewModel = koinViewModel()
    val state by viewModel.state.collectAsState()
    var searchText by remember { mutableStateOf("") }

    val scope = rememberCoroutineScope()
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var isSheetVisible by remember { mutableStateOf(false) }

    val currentSortType = state.lastSortState
    val currentFilters = state.currentFilterState

    val refreshState = rememberPullToRefreshState()
    LaunchedEffect(state.pokList) {
        if (searchText.isNotEmpty()) {
            viewModel.searchPoks(searchText)
        }
    }
    if (isSheetVisible) {
        ModalBottomSheet(
            onDismissRequest = {
                scope.launch {
                    sheetState.hide()
                    isSheetVisible = false
                }
            },
            sheetState = sheetState,
            dragHandle = { SheetDragHandle() }
        ) {
            FilterScreen(
                currentSortType = currentSortType,
                sortPoks = { sortingType ->
                    viewModel.setSortType(sortingType)
                },
                onApplyButtonClick = {
                    viewModel.applyFilters()
                    scope.launch {
                        sheetState.hide()
                        isSheetVisible = false
                    }
                },
                currentSelectedFilters = currentFilters,
                onSelectionChanged = { selectedFilters ->
                    viewModel.setCurrentFilterState(selectedFilters)
                }
            )
        }
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .pullToRefresh(
                state = refreshState,
                isRefreshing = state.isLoading,
                onRefresh = {
                    if (!state.isLoading) {
                        viewModel.loadAllPoks()
                    }
                }
            )
            .pointerInput(Unit) {
                detectVerticalDragGestures(
                    onVerticalDrag = { change, dragAmount ->
                    },
                    onDragEnd = {
                        if (!state.isLoading) {
                            viewModel.loadAllPoks()
                        }
                    }
                )
            }
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    top = Dimens.PaddingMedium,
                    start = Dimens.PaddingMedium,
                    end = Dimens.PaddingMedium
                )
                .windowInsetsPadding(WindowInsets.navigationBars)
        ) {
            Icon(
                painter = painterResource(R.drawable.main_icon),
                contentDescription = null,
                modifier = Modifier
                    .scale(0.7f),
                tint = Color.Unspecified
            )
            SearchAndFilterRow(
                searchText = searchText,
                onTextChanged = { newText ->
                    searchText = newText
                    if (newText == "") {
                        viewModel.filterPoks()
                    } else {
                        viewModel.searchPoks(newText)
                    }
                },
                onFilterClick = {
                    isSheetVisible = true
                    scope.launch { sheetState.show() }
                },
                onCancelClick = {
                    searchText = ""
                    viewModel.filterPoks()
                }
            )
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                when {
                    state.isLoading -> {
                        LoadingState(
                            text = stringResource(
                                R.string.loading_progress,
                                state.loadedPoks,
                                state.totalPoks
                            )
                        )
                    }

                    state.noInternet -> {
                        ErrorStates(
                            icon = painterResource(R.drawable.signal_disconnected_24dp),
                            text = stringResource(R.string.no_internet_warning),
                            loadCounter = stringResource(
                                R.string.loading_progress,
                                state.loadedPoks,
                                state.totalPoks
                            )
                        )
                    }

                    state.serverError -> {
                        ErrorStates(
                            icon = painterResource(R.drawable.error_24dp),
                            text = stringResource(R.string.server_error),
                            loadCounter = stringResource(
                                R.string.loading_progress,
                                state.loadedPoks,
                                state.totalPoks
                            )
                        )
                    }
                }
            }
            if (state.nothingFound) {
                NothingFoundState()
            }
            PokGrid(
                currentSortingType = currentSortType,
                items = if (searchText.isEmpty()) state.pokList else state.foundPoks,
                onPokItemClick = { pokId ->
                    navController.navigate("pok_unit_screen/$pokId")
                }
            )
        }
    }
}
