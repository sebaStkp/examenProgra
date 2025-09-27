package com.example.seba.profile.domain.model.summaryTest
import com.example.seba.features.profile.domain.model.Summary
import junit.framework.TestCase.assertEquals
import org.junit.Test


class summaryTest {
    @Test

    fun testSummaryValid() {
        val summary = Summary("Este es un resumen válido.")
        assertEquals("Este es un resumen válido.", summary.toString())
    }


    @Test(expected = IllegalArgumentException::class)
    fun testSummaryEmpty() {
        Summary("") // Debe lanzar excepción
    }

    @Test(expected = IllegalArgumentException::class)
    fun testSummaryTooLong() {
        val longText = "a".repeat(501)
        Summary(longText) // Debe lanzar excepción
    }
}