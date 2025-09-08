package com.example.pokemontestbyponomarenkoigor.presentation.mainScreen.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.example.pokemontestbyponomarenkoigor.data.main.PokEntity
import com.example.pokemontestbyponomarenkoigor.data.sorting.SortingType
import com.example.pokemontestbyponomarenkoigor.presentation.Dimens
import kotlinx.coroutines.launch

@Composable
fun PokGrid(
    currentSortingType: SortingType,
    items: List<PokEntity>,
    onPokItemClick: (Int) -> Unit
) {

    val listState = rememberLazyGridState()
    val scope = rememberCoroutineScope()
    val showScrollToTop by remember {
        derivedStateOf {
            listState.firstVisibleItemIndex > 0
        }
    }
    val verticalSpacing = Dimens.SpaceMedium

    val sortedItems = when (currentSortingType) {
        SortingType.NAME -> items.sortedBy { it.name }
        SortingType.NUMBER -> items.sortedBy { it.id }
        SortingType.HP -> items.sortedBy { it.hp }
        SortingType.ATTACK -> items.sortedBy { it.attack }
        SortingType.DEFENCE -> items.sortedBy { it.defence }
    }
    Box {
        LazyVerticalGrid(
            state = listState,
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(verticalSpacing),
            horizontalArrangement = Arrangement.spacedBy(Dimens.SpaceMedium)
        ) {
            items(sortedItems) { item ->
                PokItem(
                    id = item.id,
                    image = item.image ?: "",
                    text = item.name,
                    color = item.color,
                    onPokItemClick = onPokItemClick
                )

            }
        }
        if (showScrollToTop) {
            ScrollToTopButton(
                onClick = {
                    scope.launch {
                        listState.animateScrollToItem(0)
                    }
                },
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(Dimens.PaddingMedium)
            )
        }
    }
}