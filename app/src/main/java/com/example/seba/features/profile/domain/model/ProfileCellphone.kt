package com.example.seba.features.profile.domain.model

@JvmInline
value class ProfileCellphone(val value: String) {
    init {
        require(value.all { it.isDigit() } && value.length >= 8) { "Celular inválido" }
    }
    override fun toString(): String = value
}