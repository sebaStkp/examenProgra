package com.example.seba.profile.domain.model.nameTest
import com.example.seba.features.profile.domain.model.ProfileName
import org.junit.Test


class nameTest {
    @Test(expected = IllegalArgumentException::class)
    fun testNameEmpty() {
        ProfileName("")
    }

    @Test
    fun testNameValid() {
        val name = ProfileName("Juan Perez")
        assert(name.toString() == "Juan Perez")
    }
}