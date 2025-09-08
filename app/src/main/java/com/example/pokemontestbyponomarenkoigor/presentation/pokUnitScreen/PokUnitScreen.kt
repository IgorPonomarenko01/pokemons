package com.example.pokemontestbyponomarenkoigor.presentation.pokUnitScreen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import coil.compose.AsyncImage
import com.example.pokemontestbyponomarenkoigor.R
import com.example.pokemontestbyponomarenkoigor.presentation.Dimens
import com.example.pokemontestbyponomarenkoigor.presentation.topBar.TopBar
import org.koin.androidx.compose.koinViewModel

@Composable
fun PokUnitScreen(
    pokId: Int,
    onBackClick: () -> Unit
) {
    val viewModel: PokUnitViewModel = koinViewModel()
    val state by viewModel.state.collectAsState()

    LaunchedEffect(pokId) {
        viewModel.loadPok(pokId)
    }
    Scaffold(
        topBar = {
            TopBar(
                title = state.name,
                onBackClick = onBackClick
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            AsyncImage(
                model = state.image.takeIf { !it.isNullOrEmpty() },
                contentDescription = null,
                modifier = Modifier
                    .size(Dimens.PokItemIconSize)
                    .clip(MaterialTheme.shapes.small)
                    .padding(vertical = Dimens.PaddingLarge),
                contentScale = ContentScale.Fit,
                placeholder = painterResource(R.drawable.no_poks_placeholder),
                error = painterResource(R.drawable.no_poks_placeholder)
            )

            val details = listOf(
                stringResource(R.string.pok_unit_id, state.id),
                stringResource(R.string.pok_unit_name, state.name),
                stringResource(R.string.pok_unit_hp, state.hp),
                stringResource(R.string.pok_unit_attack, state.attack),
                stringResource(R.string.pok_unit_defence, state.defence),
                stringResource(R.string.pok_unit_type, state.type)
            )

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = Dimens.PaddingMedium),
                horizontalAlignment = Alignment.Start
            ) {
                details.forEach { detail ->
                    InfoText(detail)
                }
            }
        }
    }
}
