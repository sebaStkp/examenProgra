package com.example.seba.features.profile.domain.model

@JvmInline
value class ProfileEmail(val value: String) {
    init {
        require(value.contains("@")) { "Email inválido" }
    }
    override fun toString(): String = value
}