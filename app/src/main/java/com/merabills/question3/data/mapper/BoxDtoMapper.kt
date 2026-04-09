package com.merabills.question3.data.mapper

import com.merabills.question3.data.model.BoxDto
import com.merabills.question3.domain.models.Box
fun BoxDto.toDomain() = Box(id, color)