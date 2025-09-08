package com.example.pokemontestbyponomarenkoigor.presentation.filterScreen.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.stringResource
import com.example.pokemontestbyponomarenkoigor.R
import com.example.pokemontestbyponomarenkoigor.data.sorting.SortingType

@Composable
fun SortingButtonsRow(
    currentSortingType: SortingType,
    sortPoks: (SortingType) -> Unit
) {

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center
    ) {
        SortingButton(
            text = stringResource(R.string.sort_by_number),
            isActive = currentSortingType == SortingType.NUMBER,
            isLeftButton = true,
            isRightButton = false,
            sortPoks = { sortPoks(SortingType.NUMBER) }
        )
        SortingButton(
            text = stringResource(R.string.sort_by_name),
            isActive = currentSortingType == SortingType.NAME,
            isLeftButton = false,
            isRightButton = false,
            sortPoks = { sortPoks(SortingType.NAME) }
        )
        SortingButton(
            text = stringResource(R.string.sort_by_hp),
            isActive = currentSortingType == SortingType.HP,
            isLeftButton = false,
            isRightButton = false,
            sortPoks = { sortPoks(SortingType.HP) }
        )
        SortingButton(
            text = stringResource(R.string.sort_by_attack),
            isActive = currentSortingType == SortingType.ATTACK,
            isLeftButton = false,
            isRightButton = false,
            sortPoks = { sortPoks(SortingType.ATTACK) }
        )
        SortingButton(
            text = stringResource(R.string.sort_by_defence),
            isActive = currentSortingType == SortingType.DEFENCE,
            isLeftButton = false,
            isRightButton = true,
            sortPoks = { sortPoks(SortingType.DEFENCE) }
        )
    }
}