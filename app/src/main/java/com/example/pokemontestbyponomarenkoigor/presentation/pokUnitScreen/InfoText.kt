package com.example.pokemontestbyponomarenkoigor.presentation.pokUnitScreen

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.pokemontestbyponomarenkoigor.presentation.Dimens

@Composable
fun InfoText(text: String) {
    Text(
        text = text,
        style = MaterialTheme.typography.bodyLarge,
        modifier = Modifier.padding(bottom = Dimens.PaddingSmall)
    )
}