package org.example.lessons.lessons28.homeworks

import java.time.Instant
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.OffsetDateTime
import java.time.OffsetTime
import java.time.Period
import java.time.Year
import java.time.YearMonth
import java.time.ZoneId
import java.time.ZoneOffset
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter
import java.time.temporal.Temporal

fun main() {
//Задание 1:
    val currentTimestamp: Instant = Instant.now()
    println(currentTimestamp)

//Задание 2:
    val myBirthday: LocalDate = LocalDate.of(1989, 7, 11)
    println(myBirthday)

//Задание 3:
    val birthday = LocalDate.of(1989, 7, 11)
    val today = LocalDate.now()
    val period: Period = Period.between(birthday, today)
    println("Лет: ${period.years}")

//Задание 5:
    val objects: List<Temporal> = listOf(
        LocalDate.of(2023, 2, 25),
        LocalTime.of(14, 30, 45),
        LocalDateTime.of(2023, 2, 25, 14, 30, 45),
        ZonedDateTime.of(2023, 2, 25, 14, 30, 45, 0, ZoneId.of("Europe/Moscow")),
        OffsetDateTime.of(2023, 2, 25, 14, 30, 45, 0, ZoneOffset.ofHours(3)),
        OffsetTime.of(14, 30, 45, 0, ZoneOffset.ofHours(3)),
        Instant.ofEpochSecond(1677321045),
        YearMonth.of(2023, 2),
        Year.of(2023)
    )
    objects.forEach {
        println("Custom: ${formatTemporalCustom(it)} | ISO: ${formatTemporalISO(it)}")
    }

//Задание 6:
    LocalDate.of(1950, 6, 1).identifyGeneration()  // Бумер
    LocalDate.of(2000, 1, 1).identifyGeneration()  // Зумер
    LocalDate.of(1985, 1, 1).identifyGeneration()  // Не определено

//Задание 7:
    val date1 = LocalDate.of(2023, 2, 25)
    val date2 = LocalDate.of(2024, 2, 25)

    val formatter = DateTimeFormatter.ofPattern("MMMM dd")
    println(formatter.format(date1))
    println(formatter.format(date2))

//Задание 8:
    val formatted1 = formatter.format(date1.plusDays(10))
    println(formatted1)  // March 07

//Задание 9:
    val formatted2 = formatter.format(date2.plusDays(10))
    println(formatted2)  // March 06
}

//Задание 4:
//Вариант 1:
fun formatTemporalCustom(temporal: Temporal): String {
    val sb = StringBuilder()
    if (temporal.isSupported(java.time.temporal.ChronoField.HOUR_OF_DAY)) {
        sb.append("${temporal.get(java.time.temporal.ChronoField.HOUR_OF_DAY)}:")
        sb.append("${temporal.get(java.time.temporal.ChronoField.MINUTE_OF_HOUR)}:")
        sb.append("${temporal.get(java.time.temporal.ChronoField.SECOND_OF_MINUTE)}")
    }
    if (temporal is ZonedDateTime) {
        sb.append(" ${temporal.zone}")
    } else if (temporal is OffsetDateTime) {
        sb.append(" ${temporal.offset}")
    } else if (temporal is OffsetTime) {
        sb.append(" ${temporal.offset}")
    }
    return sb.toString().ifEmpty { temporal.toString() }
}
//Вариант 2:
fun formatTemporalISO(temporal: Temporal): String {
    return when (temporal) {
        is LocalDate -> DateTimeFormatter.ISO_LOCAL_DATE.format(temporal)
        is LocalTime -> DateTimeFormatter.ISO_LOCAL_TIME.format(temporal)
        is LocalDateTime -> DateTimeFormatter.ISO_LOCAL_DATE_TIME.format(temporal)
        is ZonedDateTime -> DateTimeFormatter.ISO_ZONED_DATE_TIME.format(temporal)
        is OffsetDateTime -> DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(temporal)
        is OffsetTime -> DateTimeFormatter.ISO_OFFSET_TIME.format(temporal)
        is Instant -> DateTimeFormatter.ISO_INSTANT.format(temporal)
        is YearMonth -> DateTimeFormatter.ofPattern("yyyy-MM").format(temporal)
        is Year -> DateTimeFormatter.ofPattern("yyyy").format(temporal)
        else -> temporal.toString()
    }
}

//Задание 6:
private val BOOMER_START = LocalDate.of(1946, 1, 1)
private val BOOMER_END = LocalDate.of(1964, 12, 31)
private val ZOOMER_START = LocalDate.of(1997, 1, 1)
private val ZOOMER_END = LocalDate.of(2012, 12, 31)

fun LocalDate.identifyGeneration() {
    when {
        !this.isBefore(BOOMER_START) && !this.isAfter(BOOMER_END) -> println("Бумер")
        !this.isBefore(ZOOMER_START) && !this.isAfter(ZOOMER_END) -> println("Зумер")
        else -> println("Не определено")
    }
}