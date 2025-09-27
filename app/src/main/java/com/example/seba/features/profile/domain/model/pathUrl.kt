package com.example.seba.features.profile.domain.model

@JvmInline
value class pathUrl(val value: String) {
    init{
        require(value.startsWith("https://")){
            "UrlPath must start with 'https'"
        }
        require(value.isNotEmpty()){
            "UrlPath must not be empty"
        }
    }

    override fun toString(): String = value
}