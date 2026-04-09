package com.merabills.question3.presentation.features.mainScreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.merabills.question3.data.MainRepositoryImpl
import com.merabills.question3.presentation.model.RowUi
import com.merabills.question3.domain.utils.Result
import com.merabills.question3.domain.models.Row
import com.merabills.question3.presentation.mapper.toUi
import com.merabills.question3.presentation.model.BoxUi
import com.merabills.question3.presentation.utils.UiState
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MainViewModel: ViewModel() {
    private val repository = MainRepositoryImpl()
    private val _rowUiState = MutableStateFlow<UiState<ArrayList<RowUi>>>(UiState.Loading)
    val rowState get() = _rowUiState.asStateFlow()

    init {
        getRows()
    }

    private fun getRows(){
        viewModelScope.launch(Dispatchers.IO) {
            repository.getMainData().collect {
                when(it){
                    is Result.Error -> _rowUiState.emit(UiState.Error(it.message, it.exception, it.code))
                    Result.Loading -> _rowUiState.emit(UiState.Loading)
                    is Result.Success<ArrayList<Row>> -> _rowUiState.emit(UiState.Success(it.data.map { row -> row.toUi() } as ArrayList<RowUi>))
                }
            }
        }
    }

    fun deleteBox(rowPos: Int, boxPos: Int) {
        val currentState = _rowUiState.value

        if (currentState is UiState.Success) {
            val rowList = currentState.data.toMutableList()
            var row = rowList.find { it.id == rowPos }
            if (row == null) return

            val boxList = row.list.toMutableList()
            boxList.removeAt(boxPos)
            row = row.copy(list = boxList as ArrayList<BoxUi>)

            rowList.forEachIndexed { index, it ->
                if (it.id == rowPos) rowList[index] = row
            }

            if (row.list.isEmpty())
                rowList.remove(row)

            viewModelScope.launch {
                _rowUiState.emit(UiState.Loading)
                delay(50)
                _rowUiState.emit(UiState.Success(rowList as ArrayList<RowUi>))
            }

        }
    }
}