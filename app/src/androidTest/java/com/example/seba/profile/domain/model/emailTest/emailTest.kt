package com.example.seba.profile.domain.model.emailTest
import com.example.seba.features.profile.domain.model.ProfileEmail
import org.junit.Test


class emailTest {
    @Test(expected = IllegalArgumentException::class)
    fun testEmailWithoutAtSymbol() {
        ProfileEmail("juan.perez.com")
    }

    @Test(expected = IllegalArgumentException::class)
    fun testEmailEmpty() {
        ProfileEmail("")
    }

    @Test
    fun testEmailValid() {
        val email = ProfileEmail("juan@perez.com")
        assert(email.toString() == "juan@perez.com")
    }
}