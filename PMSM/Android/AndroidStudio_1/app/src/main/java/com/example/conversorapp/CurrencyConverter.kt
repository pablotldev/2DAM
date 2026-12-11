package com.example.conversorapp

import java.math.BigDecimal
import java.math.RoundingMode
import java.text.NumberFormat
import java.util.Locale

internal val EUR_TO_USD_RATE = BigDecimal("1.10")

private val decimalAmount = Regex("""[+-]?(?:\d+(?:[.,]\d*)?|[.,]\d+)""")
private val incompleteAmount = Regex("""[+-]?[.,]?""")

internal fun isIncompleteAmount(input: String): Boolean = incompleteAmount.matches(input.trim())

internal fun convertToUsd(input: String): BigDecimal? {
    val amount = input.trim()
    if (!decimalAmount.matches(amount)) return null

    return amount.replace(',', '.').toBigDecimalOrNull()
        ?.multiply(EUR_TO_USD_RATE)
        ?.setScale(2, RoundingMode.HALF_UP)
}

internal fun formatDecimal(amount: BigDecimal): String =
    NumberFormat.getNumberInstance(Locale.forLanguageTag("es-ES")).apply {
        minimumFractionDigits = 2
        maximumFractionDigits = 2
    }.format(amount)
