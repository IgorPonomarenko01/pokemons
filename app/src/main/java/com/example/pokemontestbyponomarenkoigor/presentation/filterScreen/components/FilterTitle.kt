package com.example.pokemontestbyponomarenkoigor.presentation.filterScreen.components

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.pokemontestbyponomarenkoigor.presentation.Dimens

@Composable
fun FilterTitle(text: String) {
    Text(
        text = text,
        modifier = Modifier
            .padding(top = Dimens.PaddingMedium),
        fontSize = 22.sp,
        fontWeight = FontWeight.Bold
    )
}