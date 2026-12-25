package org.example.lessons.lessons30

class Calculator {

    fun add(a: Int, b: Int): Int {
        return a + b
    }
}

class Counter(var value: Int) {
    fun increment() { value++ }
    fun decrement() { value-- }
}