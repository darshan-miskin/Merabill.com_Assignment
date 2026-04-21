package com.merabills.question3.presentation.model

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable
import com.merabills.question3.presentation.utils.getRandomColor

//Separate data class for Ui Model, to keep the ui decoupled from network data
@Stable
@Immutable
data class BoxUi(val id: Int, val color: Int)