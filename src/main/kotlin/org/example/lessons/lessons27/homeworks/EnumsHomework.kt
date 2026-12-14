package org.example.lessons.lessons27.homeworks

//Задание 1:
enum class TestStatus {
    PASSED,
    BROKEN,
    FAILED
}

enum class PropertyType(val displayName: String) {
    APARTMENT("Квартира"),
    HOUSE("Дом"),
    ROOM("Комната"),
    STUDIO("Студия"),
    TOWNHOUSE("Таунхаус"),
    DUPLEX("Дуплекс");

    override fun toString(): String = displayName
}

enum class Planet(
    val displayName: String,
    val distanceFromSunAu: Double,
    val massKg: Double
) {
    MERCURY("Меркурий", 0.387, 3.301e23),
    VENUS("Венера", 0.723, 4.867e24),
    EARTH("Земля", 1.000, 5.972e24),
    MARS("Марс", 1.524, 6.417e23),
    JUPITER("Юпитер", 5.203, 1.898e27),
    SATURN("Сатурн", 9.537, 5.683e26),
    URANUS("Уран", 19.191, 8.681e25),
    NEPTUNE("Нептун", 30.069, 1.024e26);

    val distanceFromSunKm: Double
        get() = distanceFromSunAu * 149_597_870.7 // 1 а.е. в км

    val massEarths: Double
        get() = massKg / EARTH.massKg
}

//fun main() {
//    val status = TestStatus.PASSED
//    println(status)
//
//    println(PropertyType.APARTMENT.displayName)
//    println(PropertyType.HOUSE)
//
//    Planet.entries.forEach { planet ->
//        println(
//            "${planet.displayName}: " +
//                    "%.2f а.е., %.2f масс Земли".format(planet.distanceFromSunAu, planet.massEarths)
//        )
//    }
//}

//Задание 2:
fun printPropertyTypesByEnumNameLength() {
    PropertyType.entries
        .sortedBy {it.name.length}
        .forEach {println(it.displayName)}
}
//fun main() {
//    printPropertyTypesByEnumNameLength()
//}

//Задание 3:
fun runTest(block: () -> Unit): TestStatus =
    try {
        block()
        TestStatus.PASSED
    } catch (e: AssertionError) {
        TestStatus.FAILED
    } catch (e: Throwable) {
        TestStatus.BROKEN
    }

//Задание 4:
fun findFirstPlanet(predicate: (Planet) -> Boolean): Planet =
    Planet.entries.firstOrNull(predicate)
        ?: throw NoSuchElementException("Ни одна планета не подошла под условие фильтра")

//Доп.задание 1:
enum class Colors(val value: String) {
    RED_COLOR("\u001B[31m"),
    YELLOW_COLOR("\u001B[33m"),
    GREEN_COLOR("\u001B[32m"),
    RESET_COLOR("\u001B[0m")
}

const val LIGHT_SYMBOL = "\u25CF"

fun showSignal(signal: TrafficLightSignal, altDuration: Long? = null) {
    print("\r" + signal.color.value + LIGHT_SYMBOL + Colors.RESET_COLOR.value) // Выводим сигнал с возвратом каретки
    Thread.sleep(altDuration ?: signal.duration)
}

fun clear() {
    print("\r    ")
    Thread.sleep(300)
}

enum class TrafficLightSignal(
    val color: Colors,
    val duration: Long,
    val blinkTimes: Int? = null
) {
    RED(Colors.RED_COLOR, 4000),
    YELLOW(Colors.YELLOW_COLOR, 2000),
    GREEN(Colors.GREEN_COLOR, 3000, blinkTimes = 4);

    val isBlinking: Boolean
        get() = blinkTimes != null
}

fun runTrafficLight() {
    while (true) {
        showSignal(TrafficLightSignal.RED)
        clear()
        showSignal(TrafficLightSignal.YELLOW)
        clear()
        showSignal(TrafficLightSignal.GREEN)
        clear()
        val blinkCount = TrafficLightSignal.GREEN.blinkTimes ?: 0
        repeat(blinkCount) {
            showSignal(TrafficLightSignal.GREEN, altDuration = 300)
            clear()
        }
    }
}

//Доп.задание 2:
enum class CoffeeType(
    val cost: Double,
    val coffeeBase: String,
    val recommendedSugar: Int,
    val hasMilk: Boolean = false
) {
    ESPRESSO(2.50, "Espresso", 0),
    LATTE(3.00, "Latte", 2, true),
    CAPPUCCINO(2.75, "Cappuccino", 1, true),
    AMERICANO(2.25, "Americano", 0),
    NESCAFE_CLASSIC(0.50, "Nescafe Classic", 3);   // ← новый вид для QA

    fun description() =
        "The $coffeeBase ${if (hasMilk) "with" else "without"} milk costs \$$cost " +
                "and is best with $recommendedSugar spoons of sugar."
}

enum class CharacterTypes(val preferredCoffee: CoffeeType) {
    CTO(CoffeeType.ESPRESSO),
    UX_UI(CoffeeType.LATTE),
    CRM(CoffeeType.CAPPUCCINO),
    GAME_DEV(CoffeeType.LATTE),
    TEAM_LEAD(CoffeeType.ESPRESSO),
    BACKEND_DEV(CoffeeType.AMERICANO),
    PM(CoffeeType.CAPPUCCINO),
    SYSADMIN(CoffeeType.AMERICANO),
    QA(CoffeeType.NESCAFE_CLASSIC);
}

fun recommendCoffee(character: CharacterTypes): CoffeeType =
    character.preferredCoffee

fun main() {
    CharacterTypes.entries.forEach { character ->
        val coffee = recommendCoffee(character)
        println("${character.name.padEnd(12)} → ${coffee.coffeeBase}")
        println("   ${coffee.description()}")
    }
}
