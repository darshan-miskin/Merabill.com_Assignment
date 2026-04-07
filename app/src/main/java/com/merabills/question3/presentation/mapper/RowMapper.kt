package com.merabills.question3.presentation.mapper

import com.merabills.question3.domain.models.Row
import com.merabills.question3.presentation.model.RowUi

fun Row.toUi() = RowUi(number, list.map { boxUi -> boxUi.toUi() })