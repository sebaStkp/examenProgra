package com.example.seba.features.profile.data.repository

import com.example.seba.features.profile.domain.model.ProfileModel
import com.example.seba.features.profile.domain.repository.IProfileRepository

class ProfileRepository: IProfileRepository {
    override fun fetchData(): Result<ProfileModel> {
        return Result.success(ProfileModel(
            name = "Homero",
            email = "omero@gmail.com",
            cellphone = "71722165",
            pathUrl = "https://www.viaempresa.cat/uploads/s1/43/99/69/homer.jpg",
            summary = "Ciudadano de SpringField"
        ))
    }
}