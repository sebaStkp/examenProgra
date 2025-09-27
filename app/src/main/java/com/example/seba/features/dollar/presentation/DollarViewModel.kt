package com.example.seba.features.dollar.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.seba.features.dollar.domain.model.DollarModel
//import com.calyrsoft.ucbp1.features.dollar.domain.usecase.FindCotizacionUseCase
import com.example.seba.features.dollar.domain.usecase.FetchDollarUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlin.invoke


class DollarViewModel(
    val fetchDollarUseCase: FetchDollarUseCase
): ViewModel() {
    sealed class DollarStateUI{
        object Loading: DollarStateUI()
        class Error(val message: String): DollarStateUI()
        class Success(val data: DollarModel) : DollarStateUI()

    }
    init {
        getDollar()
    }


    //private val _state = MutableStateFlow<DollarStateUI>(DollarStateUI.Init)
    private val _state = MutableStateFlow<DollarStateUI>(DollarStateUI.Loading)


    val state: StateFlow<DollarStateUI> = _state.asStateFlow()


//    fun getDollar(tipoMoneda: String) { //evento desencadenador, cambiar diferentes estados a mi var mutable
//        viewModelScope.launch(Dispatchers.IO){
//            _state.value = DollarStateUI.Loading // cambiando el estado
//            var result = usecase.invoke(tipoMoneda) //
//
//            result.fold(
//                {
//                        user -> _state.value = DollarStateUI.Success(user)
//                },
//                {
//                        error -> _state.value = DollarStateUI.Error(message = error.message ?: "Error desconocido")
//                }
//            )
//        }
//    }

    fun getDollar() {
        viewModelScope.launch(Dispatchers.IO) {
            fetchDollarUseCase.invoke().collect {
                    data -> _state.value = DollarStateUI.Success(data) }
        }
    }

}