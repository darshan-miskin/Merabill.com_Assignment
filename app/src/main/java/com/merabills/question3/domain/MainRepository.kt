package com.merabills.question3.domain

import com.merabills.question3.domain.models.Row
import com.merabills.question3.domain.utils.Result
import kotlinx.coroutines.flow.Flow

interface MainRepository {
    fun getMainData(): Flow<Result<ArrayList<Row>>>
}