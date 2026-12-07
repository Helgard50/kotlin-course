package org.example.lessons.lessons25

import java.io.File

fun main() {
//    val list = mutableListOf(1, 2, 3)
//    println(list.size)
//    list.add(3)
//    println(list.size)
//// То же используя with
//    with(list) {
//        println(size)
//        add(4)
//        println(size)
//    }
//
//
//    list.add(5)
//    val result = list.sum()
//// То же используя run
//    val resultWithRun = list.run {
//        add(5)
//        sum()
//    }


    val s = File("example.txt").inputStream()
    val content = s.readBytes()
    println(content)
    s.close()
// То же используя use
    File("example.txt").inputStream().use {
        val content = it.readBytes()
        println(content.size)
    }


    val list = mutableListOf<Int>()
    list.add(1)
    list.add(2)
// То же используя apply
    val list1 = mutableListOf<Int>().apply {
        add(1)
        add(2)
    }


    list.also {
        println("Добавляем 3")
    }.add(3)


    val str: String? = "Hello"
    str?.let {
        println(it.length)  // Выполняется только если str не null
    }
}