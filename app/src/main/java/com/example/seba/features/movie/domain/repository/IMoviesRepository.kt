package com.example.seba.features.movie.domain.repository

import com.example.seba.features.movie.domain.model.MovieModel

interface IMoviesRepository {
    suspend fun fetchPopularMovies(): Result<List<MovieModel>>
}