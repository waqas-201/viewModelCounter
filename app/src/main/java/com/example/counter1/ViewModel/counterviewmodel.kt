package com.example.counter1.ViewModel
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow


data class CounterState(
    val count: Int = 0
)



class  CounterViewModel : ViewModel() {
    // lets make our sate mutable inside class only so we can mutate and preform operations
private  val  _uiState = MutableStateFlow(CounterState())
    // make it availabe to outsider but immutable read only
    val uiState: StateFlow<CounterState> = _uiState

    fun increment() {
        _uiState.value = _uiState.value.copy(count = _uiState.value.count + 1)
    }

    fun decrement() {
        val currentCount = _uiState.value.count
        if(currentCount > 0){
        _uiState.value = _uiState.value.copy(count = _uiState.value.count - 1)
    }}

    fun reset() {
        _uiState.value = _uiState.value.copy(count = 0)
    }

}