package com.merabills.question3.data

import com.merabills.question3.data.mapper.toDomain
import com.merabills.question3.data.model.BoxDto
import com.merabills.question3.data.model.RowDto
import com.merabills.question3.domain.models.Row
import com.merabills.question3.domain.utils.Result
import com.merabills.question3.domain.MainRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.random.Random

class MainRepositoryImpl: MainRepository {
    override fun getMainData(): Flow<Result<List<Row>>> = flow {
        val rows = ArrayList<RowDto>()
        repeat(10_000){ rowNumber ->
            val boxes = ArrayList<BoxDto>()
            repeat(Random(rowNumber).nextInt(1, 100)){ boxNumber ->
                boxes.add(BoxDto(boxNumber))
            }
            rows.add(RowDto(rowNumber, boxes))
        }
        //Simulate network call, above code can also be placed in RemoteDataSource.kt

        //with a little change, data from local data source(database), can also be fetched & inserted here
        emit(Result.Success(rows.map { it.toDomain() }))
    }

}