package ru.vchernysheva.thousandscourses.core.date

import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

fun String.toLocalizedDate(
    locale: Locale = Locale.getDefault()
): String {
    val inputFormatter = DateTimeFormatter.ISO_LOCAL_DATE
    val outputFormatter = DateTimeFormatter.ofPattern("d MMMM yyyy", locale)

    val formatted = LocalDate.parse(this, inputFormatter)
        .format(outputFormatter)

    val parts = formatted.split(" ")

    return if (parts.size >= 3) {
        val day = parts[0]
        val month = parts[1].replaceFirstChar {
            if (it.isLowerCase()) it.titlecase(locale) else it.toString()
        }
        val year = parts[2]

        "$day $month $year"
    } else {
        formatted
    }
}

fun String.toSortableLocalDate(): LocalDate =
    LocalDate.parse(this)




