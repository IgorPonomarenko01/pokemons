package com.example.pokemontestbyponomarenkoigor.presentation.filterScreen.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.pokemontestbyponomarenkoigor.data.filter.PokType
import com.example.pokemontestbyponomarenkoigor.presentation.Dimens

@Composable
fun FilterGrid(
    currentSelectedFilters: List<PokType>,
    onSelectionChanged: (List<PokType>) -> Unit,
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(5),
        modifier = Modifier
            .padding(vertical = Dimens.PaddingSmall)
            .fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(Dimens.PaddingMedium)
    ) {
        items(PokType.entries.size) { index ->
            val pokType = PokType.entries[index]
            FilterButton(
                selected = currentSelectedFilters.contains(pokType),
                onClick = {
                    val newSelection = if (currentSelectedFilters.contains(pokType)) {
                        currentSelectedFilters - pokType
                    } else {
                        currentSelectedFilters + pokType
                    }
                    onSelectionChanged(newSelection)
                },
                text = pokType.typeName,
                color = pokType.color
            )
        }
    }
}