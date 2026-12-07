package org.example.lessons.lessons14.homeworks

class Smartphone(
    val brand: String,
    val model: String,
    var batteryLevel: Int
) {
    fun showInfo() {
        println("Производитель: $brand, Модель: $model")
    }
    fun showBatteryLevel() {
        println("Уровень заряда: $batteryLevel")
    }
    fun charge() {
        batteryLevel = 100
        println("Смартфон полностью заряжен: $batteryLevel")
    }
}