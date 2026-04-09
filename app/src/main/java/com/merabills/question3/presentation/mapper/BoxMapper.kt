package com.merabills.question3.presentation.mapper

import com.merabills.question3.domain.models.Box
import com.merabills.question3.presentation.model.BoxUi

fun Box.toUi() = BoxUi(id, color)