package com.merabills.question3.presentation.model

import com.merabills.question3.presentation.utils.getRandomColor

//Separate data class for Ui Model, to keep the ui decoupled from network data
data class BoxUi(val id: Int, val color: Int)