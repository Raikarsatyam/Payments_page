package com.example.paymentspage.utils

import java.text.SimpleDateFormat
import java.util.*

/**
 * Utility functions for formatting values.
 */
object FormatUtils {
    /**
     * Formats a double value as currency with TK prefix.
     *
     * @param amount The amount to format
     * @return Formatted currency string (e.g., "TK 10,000")
     */
    fun formatCurrency(amount: Double): String {
        return "TK ${String.format("%,d", amount.toInt())}"
    }

    /**
     * Formats a double value as currency with decimal places.
     *
     * @param amount The amount to format
     * @return Formatted currency string with decimals (e.g., "TK 10,000.00")
     */
    fun formatCurrencyDecimal(amount: Double): String {
        return "TK ${String.format("%,.0f", amount)}"
    }

    /**
     * Gets the ordinal suffix for a number (st, nd, rd, th).
     *
     * @param number The number to get the suffix for
     * @return The ordinal suffix (e.g., "st", "nd", "rd", "th")
     */
    fun getOrdinalSuffix(number: Int): String {
        return when {
            number % 100 in 11..13 -> "th"
            number % 10 == 1 -> "st"
            number % 10 == 2 -> "nd"
            number % 10 == 3 -> "rd"
            else -> "th"
        }
    }

    /**
     * Formats a date using the specified pattern.
     *
     * @param date The date to format
     * @param pattern The date pattern (default: "dd MMMM yyyy")
     * @return Formatted date string
     */
    fun formatDate(date: Date, pattern: String = "dd MMMM yyyy"): String {
        val dateFormat = SimpleDateFormat(pattern, Locale.getDefault())
        return dateFormat.format(date)
    }
}

