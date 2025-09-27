package com.example.seba.features.github.data.repository

import com.example.seba.features.github.data.datasource.GithubRemoteDataSource
import com.example.seba.features.github.data.error.DataException
import com.example.seba.features.github.domain.error.Failure
import com.example.seba.features.github.domain.model.UserModel
import com.example.seba.features.github.domain.repository.IGithubRepository

class GithubRepository(
    val remoteDataSource: GithubRemoteDataSource
): IGithubRepository {
    override suspend fun findByNick(value: String): Result<UserModel> {
        if(value.isEmpty()) {
            return Result.failure(Exception("El campo no puede estar vacio"))
        }
        val response = remoteDataSource.getUser(value)

        response.fold(
            onSuccess = {
                    it ->
                return Result.success(UserModel(
                    nickname = it.login,
                    pathUrl = it.url,
                    name = it.name ?: "Desconocido",
                    company = it.company ?: "Desconocido",
                    bio = it.bio ?: "Desconocido"
                ))
            },
            onFailure = { exception ->
                val failure = when (exception) {
                    is DataException.Network -> Failure.NetworkConnection
                    is DataException.HttpNotFound -> Failure.NotFound
                    is DataException.NoContent -> Failure.EmptyBody
                    is DataException.Unknown -> Failure.Unknown(exception)
                    else -> Failure.Unknown(exception)
                }
                return Result.failure(failure)
            }
        )
    }
}