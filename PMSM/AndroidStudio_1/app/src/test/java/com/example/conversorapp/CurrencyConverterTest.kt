package com.example.conversorapp

import java.math.BigDecimal
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class CurrencyConverterTest {
    @Test
    fun acceptsCommaAndPointAsDecimalSeparators() {
        assertEquals(BigDecimal("28.05"), convertToUsd(" 25,50 "))
        assertEquals(BigDecimal("28.05"), convertToUsd("25.50"))
        assertEquals(BigDecimal("0.55"), convertToUsd(".5"))
    }

    @Test
    fun rejectsInvalidOrAmbiguousAmounts() {
        listOf("", " ", ",", "10 euros", "1.234,56", "NaN", "Infinity").forEach { input ->
            assertNull(input, convertToUsd(input))
        }
    }

    @Test
    fun roundsHalfCentsWithoutLosingPrecision() {
        assertEquals(BigDecimal("0.06"), convertToUsd("0.05"))
        assertEquals(BigDecimal("-0.06"), convertToUsd("-0.05"))
        assertEquals(
            BigDecimal("10999999999999999.99"),
            convertToUsd("9999999999999999.99")
        )
    }

    @Test
    fun formatsResultWithSpanishDecimalAndThousandsSeparators() {
        assertEquals("12.345,60", formatDecimal(BigDecimal("12345.60")))
    }
}
