package org.example.lessons.lessons27

import org.example.lessons.lessons27.Nums.*

object NumsObject {
    const val ONE = "ONE"
    const val TWO = "TWO"
    const val THREE = "THREE"
    const val FOUR = "FOUR"
}

enum class Nums {
    ONE,
    TWO,
    THREE,
    FOUR
}

fun main() {
    NumsObject.ONE
    val t: Nums = Nums.ONE
    println(Nums.ONE)
    for (n in Nums.entries) {
        println(n)
    }
}

fun printNum(num: Nums) {
    when(num) {
        ONE -> println(1)
        TWO -> TODO()
        THREE -> TODO()
        FOUR -> TODO()
    }
}

enum class DayOfWeek(val dayNumber: Int, val isWeekend: Boolean) {
    MONDAY(1, false),
    TUESDAY(2, false),
    WEDNESDAY(3, false),
    THURSDAY(4, false),
    FRIDAY(5, false),
    SATURDAY(6, true),
    SUNDAY(7, true);

    companion object {
        fun getDay(dayNumber: Int): DayOfWeek {
            return entries.firstOrNull { it.dayNumber == dayNumber }
                ?: throw IllegalArgumentException("Нет дня недели с номером $dayNumber")
        }
    }

    fun printDayType() {
        if(isWeekend) println("$name is a weekend")
        else println("$name is a weekday")
    }
}

enum class CoffeeType(val cost: Double, val coffeeBase: String, val recommendedSugar: Int, val hasMilk: Boolean = false) {
    ESPRESSO(2.50, "Espresso", 0),
    LATTE(3.00, "Latte", 2, true),
    CAPPUCCINO(2.75, "Cappuccino", 1, true),
    AMERICANO(2.25, "Americano", 0);

    fun description() = "The $coffeeBase ${if (hasMilk) "with" else "without"} milk costs \$$cost and is best with $recommendedSugar spoons of sugar."
}