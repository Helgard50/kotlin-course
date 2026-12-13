package org.example.lessons.lessons26.homeworks

import java.io.File

fun main() {
// Задание 1:
//    File("workspace/task1/example.txt").also {
//        it.parentFile.mkdirs()
//        it.writeText("Hello, Kotlin!")
//        println("Файл существует: ${it.exists()}")
//    }

// Задание 2:
//    val directory = File("workspace/task2/testDir")
//    directory.mkdirs()
//    println("Это директория: ${directory.isDirectory}")
//    println("Абсолютный путь: ${directory.absolutePath}")

//Задание 3:
//    File("workspace/task3/structure").also { structure ->
//        structure.resolve("myDir").also { myDir ->
//            myDir.resolve("subDir1").mkdirs()
//            myDir.resolve("subDir2").mkdirs()
//
//            println("myDir содержит subDir1: ${myDir.resolve("subDir1").isDirectory}")
//            println("myDir содержит subDir2: ${myDir.resolve("subDir2").isDirectory}")
//        }
//    }

//Задание 4:
//    File("workspace/task4/temp").also { temp ->
//        temp.mkdirs()
//
//        temp.resolve("dir1").mkdirs()
//        temp.resolve("dir2/subDir").mkdirs()
//
//        temp.resolve("file1.txt").writeText("Hello, Kotlin!")
//        temp.resolve("dir1/file2.txt").writeText("File inside dir1")
//        temp.resolve("dir2/subDir/file3.txt").writeText("File inside subDir")
//
//        println("Структура создана: ${temp.exists()}")
//
//        temp.parentFile.deleteRecursively()
//
//        println("Директория task4 существует: ${temp.parentFile.exists()}")
//    }

//Задание 5:
//    File("workspace/task5/config/config.txt").also { file ->
//        file.parentFile.mkdirs()
//
//        file.writeText(
//            """
//            name=Kotlin
//            version=2.0
//            language=JVM
//            platform=Android
//            """.trimIndent()
//        )
//
//        file.readLines().forEach { line ->
//            println(line.substringAfter("="))
//        }
//    }

//Задание 6:
//    File("workspace").walkTopDown().also { files ->
//        println("Директории:")
//
//        files.filter { it.isDirectory }.forEach {
//            println(it.path)
//        }
//
//        println("\nФайлы:")
//
//        files.filter { it.isFile }.forEach {
//            println(it.path)
//        }
//    }

//Задание 7:
//    File("workspace/task7/docs").also { docs ->
//        docs.mkdirs()
//
//        docs.resolve("readme.md").also { file ->
//            if (!file.exists()) {
//                file.writeText("This is a README file.")
//            }
//
//            println("Содержимое файла: ${file.readText()}")
//        }
//    }

//Задание 8:
    File("workspace/task8").also { task ->
        val data = task.resolve("data")
        val backup = task.resolve("backup")

        data.resolve("1/4/prod/data14.mysql").apply {
            parentFile.mkdirs()
            writeText("Data 14")
        }

        data.resolve("2/3/prod/data23.mysql").apply {
            parentFile.mkdirs()
            writeText("Data 23")
        }

        data.resolve("5/2/prod/data52.mysql").apply {
            parentFile.mkdirs()
            writeText("Data 52")
        }

        backup.mkdirs()

        data.walkTopDown()
            .filter { it.isFile }
            .forEach { file ->
                val relativePath = file.relativeTo(data)
                val destination = backup.resolve(relativePath)

                destination.parentFile.mkdirs()
                file.copyTo(destination, overwrite = true)
            }
    }
}