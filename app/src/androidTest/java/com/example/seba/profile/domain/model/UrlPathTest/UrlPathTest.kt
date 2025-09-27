package com.example.seba.profile.domain.model.UrlPathTest

import com.example.seba.features.profile.domain.model.pathUrl
import org.junit.Test

class UrlPathTest {
    @Test(expected = IllegalArgumentException::class)
    fun testUrlPathWithoutHttps() {
        pathUrl("myurl")
    }

    @Test(expected = IllegalArgumentException::class)
    fun testUrlPathEmpty() {
        pathUrl("")
    }
}