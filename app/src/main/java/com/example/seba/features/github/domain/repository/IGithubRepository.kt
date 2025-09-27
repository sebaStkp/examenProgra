package com.example.seba.features.github.domain.repository

import com.example.seba.features.github.domain.model.UserModel

interface IGithubRepository {
    suspend fun findByNick(value: String): Result<UserModel>
}