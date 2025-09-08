package com.example.pokemontestbyponomarenkoigor.presentation.mainScreen.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.sp
import com.example.pokemontestbyponomarenkoigor.R
import com.example.pokemontestbyponomarenkoigor.presentation.Dimens

@Composable
fun SearchAndFilterRow(
    searchText: String,
    onTextChanged: (String) -> Unit,
    onCancelClick: () -> Unit,
    onFilterClick: () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        TextField(
            modifier = Modifier
                .weight(1f),
            value = searchText,
            onValueChange = { newText -> onTextChanged(newText) },
            placeholder = {
                Text(
                    stringResource(R.string.search_placeholder),
                    color = Color.Gray,
                    fontSize = 18.sp
                )
            },
            singleLine = true,
            colors = TextFieldDefaults.colors(
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent,
                disabledIndicatorColor = Color.Transparent,
                focusedContainerColor = Color.Transparent,
                disabledContainerColor = Color.Transparent,
                unfocusedContainerColor = Color.Transparent
            )
        )
        if (searchText.isNotEmpty()) {
            Icon(
                painter = painterResource(R.drawable.close_24dp),
                contentDescription = null,
                modifier = Modifier
                    .clickable {
                        onCancelClick()
                    }
            )
        }
        Icon(
            painter = painterResource(R.drawable.filter_list_24dp),
            contentDescription = null,
            modifier = Modifier
                .padding(start = Dimens.PaddingLarge)
                .clickable { onFilterClick() }
        )
    }
}