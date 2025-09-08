package com.example.pokemontestbyponomarenkoigor.presentation.mainScreen.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.core.graphics.toColorInt
import coil.compose.AsyncImage
import com.example.pokemontestbyponomarenkoigor.R
import com.example.pokemontestbyponomarenkoigor.presentation.Dimens

@Composable
fun PokItem(
    id: Int,
    image: String,
    text: String,
    color: String,
    onPokItemClick: (Int) -> Unit
) {
    val cardColor = try {
        Color(color.toColorInt())
    } catch (e: IllegalArgumentException) {
        Color(0xFF578EFD)
    }

    val gradientBrush = Brush.verticalGradient(
        colors = listOf(
            cardColor,
            MaterialTheme.colorScheme.background
        )
    )
    Card(
        onClick = { onPokItemClick(id) },
        modifier = Modifier
            .size(Dimens.PokItemCardSize),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = Color.Transparent
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clip(MaterialTheme.shapes.medium)
                .background(gradientBrush),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                AsyncImage(
                    model = image.takeIf { !it.isNullOrEmpty() },
                    contentDescription = null,
                    modifier = Modifier
                        .size(Dimens.PokCardImageSize)
                        .clip(MaterialTheme.shapes.small),
                    contentScale = ContentScale.Crop,
                    placeholder = painterResource(R.drawable.no_poks_placeholder),
                    error = painterResource(R.drawable.no_poks_placeholder)
                )
                Spacer(modifier = Modifier.size(Dimens.SpaceSmall))
                Text(
                    modifier = Modifier
                        .padding(horizontal = Dimens.PaddingSmall),
                    text = text,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}