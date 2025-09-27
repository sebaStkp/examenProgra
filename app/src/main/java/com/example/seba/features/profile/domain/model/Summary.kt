package com.example.seba.features.profile.domain.model

@JvmInline
value class Summary(val value: String) {
    init {
        require(value.isNotBlank()) { "Resumen no puede estar vacío" }
        require(value.length <= 500) { "Resumen demasiado largo" }
    }
    override fun toString(): String = value
}