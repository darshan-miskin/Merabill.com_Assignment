package com.merabills.question3.data

import com.merabills.question3.data.mapper.toDomain
import com.merabills.question3.data.model.BoxDto
import com.merabills.question3.data.model.RowDto
import com.merabills.question3.domain.models.Row
import com.merabills.question3.domain.utils.Result
import com.merabills.question3.domain.MainRepository
import com.merabills.question3.presentation.utils.getRandomColor
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlin.math.min
import kotlin.random.Random

class MainRepositoryImpl: MainRepository {
    override fun getMainData(): Flow<Result<ArrayList<Row>>> = flow {
        val rows = ArrayList<RowDto>()

        emit(Result.Loading)

        var boxCounter = 0
        var rowCounter = 0
        while (boxCounter < 10_000){
            val boxes = ArrayList<BoxDto>()
            val end = min(100,10_000 - boxCounter)
            repeat(if (end<100) end else Random.nextInt(1, end)){
                boxes.add(BoxDto(boxCounter, getRandomColor()))
                boxCounter++
            }
            rows.add(RowDto(rowCounter, boxes))
            rowCounter++
        }
        //Simulate network/db call, above code can also be placed in LocalDataSource.kt
        delay(500)
        emit(Result.Success(rows.map { it.toDomain() } as ArrayList<Row>))
    }.flowOn(Dispatchers.IO)

}