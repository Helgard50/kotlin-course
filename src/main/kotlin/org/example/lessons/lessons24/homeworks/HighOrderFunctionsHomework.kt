package org.example.lessons.lessons24.homeworks

//1
fun task1(flag: Boolean, action: (String) -> Unit): Int {
    if (flag) {
        action("Флаг установлен")
        return 1
    } else {
        action("Флаг сброшен")
        return 0
    }
}

//2
fun Int.task2(transform: Int.(String) -> List<String>): List<String> {
    return this.transform("value=$this")
}

//3
fun <T, R> T.task3(block: T.() -> R): R {
    return this.block()
}

//4
fun task4(text: String): () -> String {
    return { text }
}

//5
fun <T> T.task5(): (String) -> T {
    return { _: String -> this }
}

//6
object Colors {
    const val RESET = "\u001B[0m"
    const val RED = "\u001B[31m"
    const val GREEN = "\u001B[32m"
    const val YELLOW = "\u001B[33m"
    const val BLUE = "\u001B[34m"
    const val PURPLE = "\u001B[35m"
    const val CYAN = "\u001B[36m"
    const val WHITE = "\u001B[37m"
}

fun String.colorize(color: String): String {
    return "$color$this${Colors.RESET}"
}

fun String.colorizeWords(rule: (String) -> String) {
    this.split(" ").forEach { word ->
        println(rule(word))
    }
}

fun colorByFeatures(word: String): String {
    return when {
        word.firstOrNull()?.isUpperCase() == true -> word.colorize(Colors.RED)   // с большой буквы
        word.length < 3                           -> word.colorize(Colors.GREEN) // короче 3
        word.length > 6                           -> word.colorize(Colors.BLUE)  // длиннее 6
        word.length % 2 == 0                      -> word.colorize(Colors.YELLOW)// чётная длина
        else                                      -> word.colorize(Colors.WHITE) // прочее
    }
}

fun cyclingColor(): (String) -> String {
    val palette = listOf(Colors.RED, Colors.GREEN, Colors.YELLOW, Colors.BLUE, Colors.PURPLE, Colors.CYAN)
    var index = 0

    return { word ->
        val color = palette[index]
        index++
        if (index >= palette.size) index = 0   // сброс на начало
        word.colorize(color)
    }
}