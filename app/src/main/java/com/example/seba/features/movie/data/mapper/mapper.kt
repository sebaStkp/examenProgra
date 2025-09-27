package com.example.seba.features.movie.data.mapper

import com.example.seba.features.dollar.data.database.entity.DollarEntity
import com.example.seba.features.dollar.domain.model.DollarModel
import com.example.seba.features.movie.data.database.MovieEntity.MovieEntity
import com.example.seba.features.movie.domain.model.MovieModel

fun MovieEntity.toModel() : MovieModel {
    return MovieModel(
        id = id,
        title= title,
        pathUrl = pathUrl,
        meGusta = meGusta ?: 0
    )
}

fun MovieModel.toEntity() : MovieEntity {
    return MovieEntity(
        id = id,
        title= title,
        pathUrl = pathUrl,
        meGusta = meGusta ?: 0
    )
}