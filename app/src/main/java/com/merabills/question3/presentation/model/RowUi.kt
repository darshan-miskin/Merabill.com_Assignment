package com.merabills.question3.presentation.model

//Separate data class for Ui Model, to keep the ui decoupled from network data
data class RowUi(val id: Int, val list: ArrayList<BoxUi>)