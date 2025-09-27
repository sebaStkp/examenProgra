package com.example.seba.features.movie.domain.usecase

import com.example.seba.features.movie.data.datasource.MovieLocalDataSource

class LikeMovieUseCase(
    private val localDataSource: MovieLocalDataSource
) {
    suspend operator fun invoke(movieId: Int, liked: Boolean) {
        localDataSource.updateLike(movieId, if (liked) 1 else 0)
    }
}