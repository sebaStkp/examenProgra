package com.example.seba.features.movie.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.seba.features.movie.data.datasource.MovieLocalDataSource
import com.example.seba.features.movie.domain.model.MovieModel

import com.example.seba.features.movie.domain.usecase.FetchPopularMoviesUseCase
import com.example.seba.features.movie.domain.usecase.LikeMovieUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch


class PopularMoviesViewModel(
    private val fetchPopularMovies: FetchPopularMoviesUseCase,
    private val localDataSource: MovieLocalDataSource,
    private val likeMovieUseCase: LikeMovieUseCase,
): ViewModel() {

    sealed class UiState {
        object Loading : UiState()
        data class Success(val movies: List<MovieModel>) : UiState()
        data class Error(val message: String) : UiState()
    }

    private val _state = MutableStateFlow<UiState>(UiState.Loading)
    val state: StateFlow<UiState> = _state.asStateFlow()

    fun fetchPopularMovies() {
        viewModelScope.launch(Dispatchers.IO) {
            _state.value = UiState.Loading
            val result = fetchPopularMovies.invoke()
            result.fold(
                onSuccess = {
                    localDataSource.insertMovies(it) // guardamos en local
                    _state.value = UiState.Success(it)
                },
                onFailure = {
                    _state.value = UiState.Error("error")
                }
            )
        }
    }


    fun likeMovie(movie: MovieModel) {
        viewModelScope.launch(Dispatchers.IO) {
            val newLike = if (movie.meGusta == 1) 0 else 1

            // Llamada al caso de uso
            likeMovieUseCase(movie.id, newLike == 1)

            // Actualizamos la lista en memoria para recomposición
            val currentList = (_state.value as? UiState.Success)?.movies ?: emptyList()
            val updatedList = currentList.map {
                if (it.id == movie.id) it.copy(meGusta = newLike) else it
            }
            _state.value = UiState.Success(updatedList)
        }
    }

}