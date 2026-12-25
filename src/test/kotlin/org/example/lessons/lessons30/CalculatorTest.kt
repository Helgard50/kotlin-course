package org.example.lessons.lessons30

import org.junit.jupiter.api.Assertions
import org.junit.jupiter.api.Test

class CalculatorTest {
    @Test
    fun add() {
        val calc = Calculator();
        Assertions.assertEquals(5, calc.add(2, 3), "2 + 3 должно быть равно 5");
    }

}