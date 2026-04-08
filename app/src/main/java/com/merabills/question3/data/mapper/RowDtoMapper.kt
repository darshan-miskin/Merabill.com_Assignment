package com.merabills.question3.data.mapper

import com.merabills.question3.data.model.RowDto
import com.merabills.question3.domain.models.Box
import com.merabills.question3.domain.models.Row

fun RowDto.toDomain() = Row(id, list.map{ box -> box.toDomain()} as ArrayList<Box>)