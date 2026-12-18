package org.example.lessons.lessons28

import java.time.Duration
import java.time.Instant
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import java.time.OffsetDateTime
import java.time.Period
import java.time.ZoneId
import java.time.ZoneOffset
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit

//Представляет момент времени относительно эпохи Unix (00:00:00 UTC 1 января 1970 года).

fun main() {
    val instant = Instant.now()
    println(instant.toEpochMilli())

    val dateTimeNow = LocalDate.now()
    val birthday = LocalDate.of(1983, 10, 2)

    val localTimeNow = LocalTime.now()
    val endOfTheMyWorkingDay = LocalTime.of(18, 0, 0, 0)

    val localDateTime = LocalDateTime.now()
    val alarmClock = LocalDateTime.of(2024, 4, 1, 9, 0, 0, 0)

// Примеры ZoneId: "Europe/Paris", "America/New_York".
    val vaticanCurrentTime = ZonedDateTime.now(ZoneId.of("Europe/Vatican"))
    val mobileWorldCongress = ZonedDateTime.of(2024, 2, 26, 10, 0, 0, 0, ZoneId.of("Europe/Madrid"))

//Примеры ZoneOffset: "+02:00", "-05:00".
    val birthdayInDubai = OffsetDateTime.of(birthday.atTime(19, 0), ZoneOffset.of("+09:00"))

    val vaticanCurrentTimeInstant = vaticanCurrentTime.toInstant()
    val birthdayInstant = birthday.atTime(19, 0).toInstant(ZoneOffset.of("+09:00"))
    val instantToZonedDateTime = instant.atZone(ZoneId.systemDefault())
    val instantToOffsetDateTime = instant.atOffset(ZoneOffset.of("-02:00"))

    LocalDate.now().plusYears(1) // Добавить один год к текущей дате
    LocalDateTime.now().plusSeconds(1) // Добавить одну секунду к текущей дате и времени
    LocalDate.now().minusYears(1) // Вычесть один год из текущей даты
    LocalDateTime.now().minusSeconds(1) // Вычесть одну секунду из текущей даты и времени
//    Period.between(startDate, endDate) // Получить разницу между двумя датами в годах, месяцах и днях
//    Duration.between(startDateTime, endDateTime) // Получить разницу между двумя моментами времени в часах, минутах и секундах
//    date1.isAfter(date2) // Проверяет, больше ли date1, чем date2
//    date1.isBefore(date2) // Проверяет, меньше ли date1, чем date2
//    date1.isEqual(date2) // Проверяет, равны ли date1 и date2

// ChronoUnit от наносекунд до полу-дней, посмотреть в реализацию plus
    val nextAlarmClock = alarmClock.plus(5, ChronoUnit.MINUTES)
    val nextBirthday = birthday.plusYears(1)

//    yyyy: год четырьмя цифрами
//    MM: месяц двумя цифрами (01 - Январь, 12 - Декабрь)
//    MMM: месяц сокращённо (янв., фев. и т.д.)
//    MMMM: месяц полностью
//    dd: день месяца двумя цифрами
//    HH: часы в 24-часовом формате
//    mm: минуты
//    ss: секунды
//    SSS: миллисекунды
//    ZZZ: часовой пояс в формате +HHmm или -HHmm
//    z: текстовое название часового пояса
//    'текст': литералы, которые будут выводиться как есть

    val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss.SSS ZZZ")
    val formattedDate = vaticanCurrentTime.format(formatter)
    println("Текущая дата и время с миллисекундами и часовым поясом: $formattedDate")
    val isoFormatter = DateTimeFormatter.ISO_DATE_TIME
    val isoFormattedDate = birthdayInDubai.format(isoFormatter)
    println(isoFormattedDate)
    val prettyFormatter = DateTimeFormatter.ofPattern("'год' yyyy', месяц' MM', день' dd")
    val prettyFormattedDate = dateTimeNow.format(prettyFormatter)
    println(prettyFormattedDate)
//    try {
//        println("При форматировании с часовым поясом помни, что в LocalDateTime его нет и будет ошибка ${localDateTime.format(formatter)}")
//    } catch (e: Throwable) {
//        e.printStackTrace()
//    }
//    try {
//        println("При форматировании LocalDate помни, что нет полей времени и будет ошибка ${birthday.format(formatter)}")
//    } catch (e: Throwable) {
//        e.printStackTrace()
//    }


    val parsedDate = LocalDate.parse(prettyFormattedDate, prettyFormatter)
    println(parsedDate)
}