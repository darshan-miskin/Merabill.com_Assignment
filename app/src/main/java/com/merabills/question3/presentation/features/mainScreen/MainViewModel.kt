package com.merabills.question3.presentation.features.mainScreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.merabills.question3.data.MainRepositoryImpl
import com.merabills.question3.presentation.model.RowUi
import com.merabills.question3.domain.utils.Result
import com.merabills.question3.domain.models.Row
import com.merabills.question3.presentation.mapper.toUi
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

    /**
     * Deletes the row locally and also notifies the server.
     *
     * @param rowId id of the row to be deleted
     * @param boxPos position of box in array which was deleted
     */
    fun deleteData(rowId: Int, boxPos: Int) : Boolean {
        var currentState = _rowUiState.value

        if (currentState is UiState.Success) {
            val rowList = currentState.data.toMutableList()
            val row = rowList.find { it.id == rowId }
            if (row == null) return false

            if (row.list.isEmpty()) {
                rowList.remove(row)
                currentState = currentState.copy(data = rowList as ArrayList<RowUi>)

                viewModelScope.launch {
//                    _rowUiState.emit(UiState.Loading)
//                    delay(50)
                    _rowUiState.emit(currentState)
                }
                return true
            }
            //Code to notify the server about deletion of item.
        }

        return false
    }
}