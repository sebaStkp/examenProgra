package com.example.seba.profile.domain.model.cellphoneTest
import com.example.seba.features.profile.domain.model.ProfileCellphone
import org.junit.Test


class cellPhoneTest {
    @Test(expected = IllegalArgumentException::class)
    fun testCellphoneWithLetters() {
        ProfileCellphone("123ABC456")
    }

    @Test(expected = IllegalArgumentException::class)
    fun testCellphoneTooShort() {
        ProfileCellphone("1234567")
    }

    @Test
    fun testCellphoneValid() {
        val cell = ProfileCellphone("12345678")
        assert(cell.toString() == "12345678")
    }

}