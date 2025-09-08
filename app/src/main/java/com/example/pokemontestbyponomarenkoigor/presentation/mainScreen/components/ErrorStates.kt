package com.example.pokemontestbyponomarenkoigor.presentation.mainScreen.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.unit.sp
import com.example.pokemontestbyponomarenkoigor.presentation.Dimens

@Composable
fun ErrorStates(
    text: String,
    icon: Painter,
    loadCounter: String
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(
            painter = icon,
            contentDescription = null
        )
        Text(
            modifier = Modifier
                .padding(Dimens.PaddingSmall),
            text = text,
            fontSize = 10.sp,
            color = Color.Gray
        )
        Text(
            text = loadCounter,
            fontSize = 10.sp,
            color = Color.Gray
        )
    }
}