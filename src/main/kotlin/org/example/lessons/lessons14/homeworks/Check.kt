package org.example.lessons.lessons14.homeworks

fun main() {
    val partyInfo: PartyPartTwo = PartyPartTwo("Москва", 44)
    partyInfo.details()

    val phone1 = Smartphone("Xiaomi", "XZ5", 56)
    val phone2 = Smartphone("OPPO", "ROKET100", 98)
    phone1.showInfo()
    phone1.showBatteryLevel()
    phone2.showInfo()
    phone2.showBatteryLevel()
    phone1.charge()
    phone2.charge()

    println("Привет, мир!")
    println("Проверка русского текста в Kotlin")
    println("Место проведения: Москва")
}