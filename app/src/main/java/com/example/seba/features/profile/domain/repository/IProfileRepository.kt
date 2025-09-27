package com.example.seba.features.profile.domain.repository

import com.example.seba.features.profile.domain.model.ProfileModel


interface IProfileRepository {
    fun fetchData(): Result<ProfileModel>
}