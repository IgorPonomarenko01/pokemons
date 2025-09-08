package com.example.pokemontestbyponomarenkoigor.presentation.filterScreen.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.graphics.toColorInt
import com.example.pokemontestbyponomarenkoigor.presentation.Dimens

@Composable
fun FilterButton(
    selected: Boolean,
    text: String,
    color: String,
    onClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(4.dp),
        modifier = Modifier
            .height(Dimens.FilterBtntHeight)
            .wrapContentWidth()
            .clickable { onClick() },
        colors = if (selected) {
            CardDefaults.cardColors(
                containerColor = try {
                    Color(color.toColorInt())
                } catch (e: IllegalArgumentException) {
                    Color(0xFF578EFD)
                }
            )
        } else {
            CardDefaults.cardColors(containerColor = Color.Transparent)
        },
        border = BorderStroke(Dimens.CardBorder, Color.LightGray)
    ) {
        Text(
            text = text,
            modifier = Modifier
                .padding(horizontal = Dimens.PaddingSmall),
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
    }
}