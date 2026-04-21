package com.merabills.question3.presentation.features.mainScreen

import android.util.Log
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.layout.LazyLayoutCacheWindow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.layoutId
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.merabills.question3.R
import com.merabills.question3.presentation.model.BoxUi
import com.merabills.question3.presentation.model.RowUi
import com.merabills.question3.presentation.utils.UiState


@OptIn(ExperimentalFoundationApi::class)
@Composable
fun MainScreen(
    paddingValues: PaddingValues,
    uiState: UiState<ArrayList<RowUi>>,
    jankState: Int,
    onResetButtonClick: () -> Unit = {},
    onBoxClick: (RowUi, BoxUi) -> Unit,
) {
    Column(
        modifier = Modifier
            .padding(paddingValues)
            .fillMaxHeight()
            .fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = String.format(stringResource(R.string.jank_stats), jankState),
                modifier = Modifier
                    .wrapContentHeight()
                    .alignByBaseline(),
                textAlign = TextAlign.Center
            )
            TextButton(
                onClick = onResetButtonClick,
                modifier = Modifier.alignByBaseline()
            ) {
                Text(text = "Reset")
            }
        }
        when (uiState) {
            is UiState.Error -> {}
            UiState.Loading -> {}
            is UiState.Success<ArrayList<RowUi>> -> {
                val rows = uiState.data
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .fillMaxHeight()
                ) {
                    items(rows, { it.id }, contentType = { it }) { row ->
                        LazyRow(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(32.dp)
                                .layoutId(row.id)
                        ) {
                            items(row.list, { it.id }, contentType = { it }) { box ->
                                Text(
                                    text = box.id.toString(),
                                    fontSize = 10.sp,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier
                                        .size(32.dp)
                                        .background(Color(box.color))
                                        .clickable(
                                            indication = null,
                                            interactionSource = remember { MutableInteractionSource() },
                                            onClick = { onBoxClick.invoke(row, box) }
                                        )
                                        .layoutId(box.id)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun Preview() {
    MainScreen(
        PaddingValues(8.dp),
        uiState = UiState.Success(data = ArrayList()),
        jankState = 0,
        onResetButtonClick = { },
    ) { rowUi, boxUi ->

    }
}