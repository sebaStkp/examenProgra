package com.example.seba.features.profile.domain.usecase

import com.example.seba.features.profile.domain.model.ProfileModel
import com.example.seba.features.profile.domain.repository.IProfileRepository

class GetProfileUseCase(
    val repository: IProfileRepository
) {
    suspend fun invoke(): Result<ProfileModel> {
        return repository.fetchData()
    }
}