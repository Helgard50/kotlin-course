package org.example.lessons.lessons25.homeworks

//Задание1:
fun timeTracker(myFunction: () -> List<Int>): Long {
    val startTime = System.currentTimeMillis()
    myFunction()
    val endTime = System.currentTimeMillis()
    return endTime - startTime
}

//fun main() {
//    val myFunction = {
//        val list = List(10000000) { (0..10000).random() }
//        list.sorted()
//    }
//    val executionTime = timeTracker(myFunction)
//    println("Время выполнения: $executionTime мс")
//}

//
class Person(val name: String, val age: Int) {
    var email: String = ""
}

class Employee(val name: String, val age: Int, val position: String) {
    var email: String = ""
    var department: String = "General"
}


//Задание3:
fun printPerson(person: Person) {
    with(person) {
        println(
            """
            Информация о человеке:
            Имя: $name
            Возраст: $age
            Почта: $email
            """.trimIndent()
        )
    }
}

//fun main() {
//    val person = Person("Alex", 30).also {
//        it.email = "alex@example.com"
//        printPerson(it)
//    }
//}

//Задание4:
//fun main() {
//    val person = Person("Alex", 30)
//
//    val employee = with(person) {
//        Employee(name, age, "QA Engineer")
//    }
//
//    println(employee.name)
//    println(employee.age)
//    println(employee.position)
//}

//Задание5:
//fun main() {
//    val person = Person("Alex", 30)
//
//    val employee = person.run {
//        Employee(name, age, "QA Engineer")
//    }
//
//    println(employee.name)
//    println(employee.age)
//    println(employee.position)
//}

//Задание6:
fun Person?.toEmployee(position: String): Employee? {
    return this?.let {
        Employee(it.name, it.age, position).apply {
            email = it.email
        }
    }
}

fun main() {
    val person: Person? = Person("Alex", 30).apply {
        email = "alex@example.com"
    }

    val employee = person.toEmployee("QA Engineer")

    println(employee?.name)
    println(employee?.age)
    println(employee?.position)
    println(employee?.email)

    val emptyPerson: Person? = null
    val emptyEmployee = emptyPerson.toEmployee("Developer")

    println(emptyEmployee)
}