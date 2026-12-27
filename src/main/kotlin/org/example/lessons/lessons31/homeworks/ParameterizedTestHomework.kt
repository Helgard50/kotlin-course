package org.example.lessons.lessons31.homeworks

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import org.junit.jupiter.params.provider.ValueSource

class PhoneNumberFormatter {

    fun formatPhoneNumber(phoneNumber: String): String {
        // Удаляем все нечисловые символы
        var digits = phoneNumber.replace("\\D".toRegex(), "")

        // Проверяем длину номера
        require(digits.length == 10 || digits.length == 11) {
            "Неверная длина номера телефона"
        }

        // Если номер состоит из 11 цифр,
        // проверяем первую цифру и удаляем её
        if (digits.length == 11) {
            require(digits.startsWith("8") || digits.startsWith("7")) {
                "Невалидный номер телефона"
            }

            digits = digits.substring(1)
        }

        // Формируем номер в стандартном формате
        return "+7 (${digits.substring(0, 3)}) " +
                "${digits.substring(3, 6)}-" +
                "${digits.substring(6, 8)}-" +
                digits.substring(8, 10)
    }
}

class PhoneNumberFormatterTest {

    private val formatter = PhoneNumberFormatter()

    // 1. Проверка корректных номеров
    @ParameterizedTest
    @CsvSource(
        "89229411111, '+7 (922) 941-11-11'",
        "79229411111, '+7 (922) 941-11-11'",
        "9229411111, '+7 (922) 941-11-11'",
        "'8 (922) 941-11-11', '+7 (922) 941-11-11'",
        "'+7 922 941 11 11', '+7 (922) 941-11-11'"
    )
    fun `formatPhoneNumber converts valid numbers`(
        input: String,
        expected: String
    ) {
        assertEquals(expected, formatter.formatPhoneNumber(input))
    }

    // 2. Проверка номеров с лишними символами
    @ParameterizedTest
    @CsvSource(
        "'abc +7 922 941 11 11', '+7 (922) 941-11-11'",
        "'телефон: 8 (922) 941-11-11', '+7 (922) 941-11-11'",
        "'+7-922-941-11-11', '+7 (922) 941-11-11'",
        "'(922)941.11.11', '+7 (922) 941-11-11'"
    )
    fun `formatPhoneNumber ignores extra characters`(
        input: String,
        expected: String
    ) {
        assertEquals(expected, formatter.formatPhoneNumber(input))
    }

    // 3. Проверка коротких и длинных номеров
    @ParameterizedTest
    @ValueSource(strings = [
        "12345",
        "123456789",
        "123456789012",
        "1234567890123",
        ""
    ])
    fun `formatPhoneNumber throws exception for invalid length`(
        input: String
    ) {
        assertThrows(IllegalArgumentException::class.java) {
            formatter.formatPhoneNumber(input)
        }
    }

    // 4. Проверка номеров с неправильным кодом страны
    @ParameterizedTest
    @ValueSource(strings = [
        "19229411111",
        "69229411111",
        "99229411111"
    ])
    fun `formatPhoneNumber throws exception for invalid prefix`(
        input: String
    ) {
        assertThrows(IllegalArgumentException::class.java) {
            formatter.formatPhoneNumber(input)
        }
    }
}
