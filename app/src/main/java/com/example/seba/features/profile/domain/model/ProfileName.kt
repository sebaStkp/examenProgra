package com.example.seba.features.profile.domain.model

@JvmInline
value class ProfileName(val value: String) {
    init {
        require(value.isNotBlank()) { "El nombre no puede estar vacío" }
    }
    override fun toString(): String = value
}