package com.merabills.question3.presentation.model

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable

//Separate data class for Ui Model, to keep the ui decoupled from network data
@Stable
@Immutable
data class RowUi(val id: Int, var list: ArrayList<BoxUi>)