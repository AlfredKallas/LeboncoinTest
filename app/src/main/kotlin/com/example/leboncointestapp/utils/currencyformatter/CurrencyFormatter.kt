package com.example.leboncointestapp.utils.currencyformatter

import java.text.NumberFormat
import java.util.Currency

interface CurrencyFormatter {

    companion object {
        const val EuroCurrencyCode = "EUR"
    }

    /**
     * Formats a monetary amount into a string representation.
     *
     * @param amount The monetary amount to format.
     * @param currencyCode The ISO 4217 currency code (e.g., "USD", "EUR").
     * @param withCurrencySymbol Whether to include the currency symbol (e.g., $, €) in the formatted string.
     * @param minimumFractionDigits The minimum number of fractional digits to display.  Must be non-negative.
     * @param maximumFractionDigits The maximum number of fractional digits to display.  Must be greater than or equal to `minimumFractionDigits`.
     * @return The formatted string representation of the monetary amount.
     *         The format is locale-dependent but generally follows the pattern:  "[Currency Symbol][Amount]".
     *         If `withCurrencySymbol` is false, the currency symbol is omitted.
     *         The amount is formatted with the specified number of fractional digits and the appropriate grouping separators for the locale.
     *
     *
     *   ## Usage example
     * ```
     * val currencyFormatter = CurrencyFormatter()
     * val formattedAmount = currencyFormatter.format(
     *     amount = 1234.56,
     *     currencyCode = "USD",
     *     withCurrencySymbol = true,
     *     minimumFractionDigits = 2,
     *     maximumFractionDigits = 2
     * ) // "$1,234.56"
     * ```
     */
    fun format(
        amount: Double,
        currencyCode: String = EuroCurrencyCode,
        withCurrencySymbol: Boolean = true,
        minimumFractionDigits: Int = 2,
        maximumFractionDigits: Int = 2,
    ): String
}

internal class CurrencyFormatterImpl : CurrencyFormatter {
    override fun format(
        amount: Double,
        currencyCode: String,
        withCurrencySymbol: Boolean,
        minimumFractionDigits: Int,
        maximumFractionDigits: Int,
    ): String {
        val format = NumberFormat.getCurrencyInstance()
        val currency = Currency.getInstance(currencyCode)
        format.currency = currency
        format.maximumFractionDigits = maximumFractionDigits
        format.minimumFractionDigits = minimumFractionDigits

        if (!withCurrencySymbol) {
            format.currency = null
        }
        return format.format(amount)
    }
}