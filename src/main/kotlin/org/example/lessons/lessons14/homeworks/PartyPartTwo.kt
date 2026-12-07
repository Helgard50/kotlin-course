package org.example.lessons.lessons14.homeworks

class PartyPartTwo(
    val location: String,
    val attendees: Int
) {
    fun details() {
        println("Место проведения: ${location}, Количество гостей: ${attendees}")
    }
}