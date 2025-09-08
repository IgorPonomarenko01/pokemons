package com.example.pokemontestbyponomarenkoigor.presentation.filterScreen.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pokemontestbyponomarenkoigor.R
import com.example.pokemontestbyponomarenkoigor.presentation.Dimens

@Composable
fun SortingButton(
    text: String,
    sortPoks: () -> Unit,
    isActive: Boolean,
    isLeftButton: Boolean,
    isRightButton: Boolean
) {

    val containerColor =
        if (isActive) MaterialTheme.colorScheme.secondaryContainer else Color.Transparent
    val shape = when {
        isLeftButton -> RoundedCornerShape(
            topStart = 24.dp,
            bottomStart = 24.dp,
            topEnd = 0.dp,
            bottomEnd = 0.dp
        )

        isRightButton -> RoundedCornerShape(
            topStart = 0.dp,
            bottomStart = 0.dp,
            topEnd = 24.dp,
            bottomEnd = 24.dp
        )

        else -> RoundedCornerShape(0.dp)
    }
    val height =
        if (isLeftButton || isRightButton) Dimens.PaddingXXLarge else Dimens.PaddingExtraLarge

    Card(
        onClick = { sortPoks() },
        modifier = Modifier
            .height(height = height)
            .width(Dimens.SortingCardWith),
        colors = CardDefaults.cardColors(containerColor = containerColor),
        shape = shape,
        border = BorderStroke(Dimens.CardBorder, Color.LightGray)
    ) {
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (isActive) {
                Icon(
                    painter = painterResource(R.drawable.check_24dp),
                    contentDescription = null,
                    modifier = Modifier
                        .size(Dimens.PaddingMedium),
                    tint = MaterialTheme.colorScheme.onSurface
                )
            }
            Text(
                text = text,
                fontSize = 8.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .weight(1f)
            )
        }
    }
}