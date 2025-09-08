package com.example.pokemontestbyponomarenkoigor.presentation.filterScreen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.example.pokemontestbyponomarenkoigor.R
import com.example.pokemontestbyponomarenkoigor.data.filter.PokType
import com.example.pokemontestbyponomarenkoigor.data.sorting.SortingType
import com.example.pokemontestbyponomarenkoigor.presentation.Dimens
import com.example.pokemontestbyponomarenkoigor.presentation.filterScreen.components.FilterGrid
import com.example.pokemontestbyponomarenkoigor.presentation.filterScreen.components.FilterTitle
import com.example.pokemontestbyponomarenkoigor.presentation.filterScreen.components.SortingButtonsRow

@Composable
fun FilterScreen(
    currentSortType: SortingType,
    currentSelectedFilters: List<PokType>,
    sortPoks: (SortingType) -> Unit,
    onApplyButtonClick: () -> Unit,
    onSelectionChanged: (List<PokType>) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = Dimens.PaddingMedium),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        FilterTitle(stringResource(R.string.sort))
        SortingButtonsRow(
            currentSortingType = currentSortType,
            sortPoks = sortPoks
        )
        FilterTitle(stringResource(R.string.filter))
        FilterGrid(
            currentSelectedFilters = currentSelectedFilters,
            onSelectionChanged = onSelectionChanged
        )
        Button(
            onClick = { onApplyButtonClick() },
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = Dimens.PaddingLarge)
        ) {
            Text(text = stringResource(R.string.apply_btn_text))
        }
    }
}