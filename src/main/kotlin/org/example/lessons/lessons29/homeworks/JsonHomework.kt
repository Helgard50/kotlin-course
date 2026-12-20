package org.example.lessons.lessons29.homeworks

import com.google.gson.Gson
import com.google.gson.GsonBuilder
import java.io.File

//Задание 1:
annotation class Serializable

@Serializable
enum class CharacterTypes {
    CTO,
    UX_UI,
    CRM, // Customer Relationship Manager
    FRONTEND_DEV,
    TEAM_LEAD,
    BACKEND_DEV,
    PM,
    SYSADMIN,
    QA
}

@Serializable
data class Employee(
    val name: String,
    val isEmployed: Boolean,
    val birthDate: String,
    val position: CharacterTypes,
    val subordinates: List<Employee> = emptyList()
)

//Задание 2:
fun main() {
    //Команда фронтенда
    val frontendDev1 = Employee(
        name = "Иван Соколов",
        isEmployed = true,
        birthDate = "1996-04-12",
        position = CharacterTypes.FRONTEND_DEV
    )
    val frontendDev2 = Employee(
        name = "Анна Морозова",
        isEmployed = true,
        birthDate = "1998-09-03",
        position = CharacterTypes.FRONTEND_DEV
    )
    val uxUiDesigner = Employee(
        name = "Ольга Кузнецова",
        isEmployed = true,
        birthDate = "1994-11-27",
        position = CharacterTypes.UX_UI
    )
    val qaFrontend = Employee(
        name = "Дмитрий Орлов",
        isEmployed = true,
        birthDate = "1997-02-18",
        position = CharacterTypes.QA
    )

    val frontendTeamLead = Employee(
        name = "Сергей Волков",
        isEmployed = true,
        birthDate = "1989-06-15",
        position = CharacterTypes.TEAM_LEAD,
        subordinates = listOf(frontendDev1, frontendDev2, uxUiDesigner, qaFrontend)
    )

    //Команда бэкенда
    val backendDev1 = Employee(
        name = "Павел Никитин",
        isEmployed = true,
        birthDate = "1993-08-21",
        position = CharacterTypes.BACKEND_DEV
    )
    val backendDev2 = Employee(
        name = "Екатерина Лебедева",
        isEmployed = true,
        birthDate = "1995-12-09",
        position = CharacterTypes.BACKEND_DEV
    )
    val sysadmin = Employee(
        name = "Артём Зайцев",
        isEmployed = true,
        birthDate = "1990-03-30",
        position = CharacterTypes.SYSADMIN
    )
    val qaBackend = Employee(
        name = "Марина Соловьёва",
        isEmployed = true,
        birthDate = "1999-07-14",
        position = CharacterTypes.QA
    )

    val backendTeamLead = Employee(
        name = "Николай Егоров",
        isEmployed = true,
        birthDate = "1987-05-02",
        position = CharacterTypes.TEAM_LEAD,
        subordinates = listOf(backendDev1, backendDev2, sysadmin, qaBackend)
    )

    //PM и CRM
    val pm = Employee(
        name = "Виктория Павлова",
        isEmployed = true,
        birthDate = "1991-10-10",
        position = CharacterTypes.PM,
        subordinates = listOf(frontendTeamLead, backendTeamLead)
    )

    val crm = Employee(
        name = "Роман Гусев",
        isEmployed = true,
        birthDate = "1992-01-25",
        position = CharacterTypes.CRM
    )

    //CTO
    val cto = Employee(
        name = "Алексей Козлов",
        isEmployed = true,
        birthDate = "1980-01-05",
        position = CharacterTypes.CTO,
        subordinates = listOf(pm, crm)
    )
}

//Задание 3:
fun ex3() {
    val gson = GsonBuilder().setPrettyPrinting().create()
    val cto = null
    gson.toJson(cto).also {
        File("structure.json").writeText(it)
    }
}

//Задание 4:

fun ex4() {
    val gson = Gson()
    val json = File("structure.json").readText()
    val cto = gson.fromJson(json, Employee::class.java)
    println(cto)
    // Задание 5
    ex5(cto).groupBy { it.position }
        .map { group -> "${group.key}: ${group.value.joinToString { it.name }}" }
        .forEach { println(it) }
}
//Задание 5:

fun ex5(arg: Employee): List<Employee> {
    return if (arg.subordinates.isNotEmpty()) {
        arg.subordinates
            .flatMap {
                ex5(it)
            } + arg.copy(subordinates = emptyList())
    } else {
        listOf(arg)
    }
}