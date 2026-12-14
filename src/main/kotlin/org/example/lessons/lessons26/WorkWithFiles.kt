package org.example.lessons.lessons26

import java.io.File

fun main() {
    val file = File("path/to/your/file.txt")
    val directory = File("path/to/your/directory")

//    if (file.exists()) {
//        println("Файл существует")
//    } else {
//        println("Файл не найден")
//    }

//    file.parentFile.mkdirs()
//    val isNewFileCreated: Boolean = file.createNewFile()
//    if (isNewFileCreated) {
//        println("Файл был создан")
//    } else {
//        println("Файл уже существует")
//    }
//
//    file.writeText("Hello, world!")
//
//    val text = file.readText()
//    println(text)

//    val isDirectoryCreated: Boolean = directory.mkdir()
//    if (isDirectoryCreated) {
//        println("Директория была создана")
//    } else {
//        println("Не удалось создать директорию")
//    }
//
//    val files = directory.listFiles()
//    files?.forEach { file ->
//        println(file.name)
//    }

//    if (file.delete()) {
//        println("Файл удален")
//    } else {
//        println("Не удалось удалить файл")
//    }

    if (directory.deleteRecursively()) {
        println("Директория и всё её содержимое удалено")
    } else {
        println("Не удалось удалить директорию")
    }
//
//    println(file.parent) // Вывод: объект File для /path/to
//
//    val sourceFile = File("/path/to/source.txt")
//    val destinationFile = File("/path/to/destination.txt")
//    sourceFile.copyTo(destinationFile, overwrite = true) // Копирует файл, перезаписывая его при необходимости
//
//    val baseDir = File("/path/to")
//    val file1 = File("/path/to/nested/file.txt")
//    println(file.toRelativeString(baseDir)) // Вывод: nested/file.txt
}

fun searchFilesUsingWalk(startDir: String, query: String): List<String> {
    return File(startDir)
        .walk() // Рекурсивный обход файлов и директорий начиная с startDir
        .filter { it.isFile && it.name.contains(query, ignoreCase = true) } // Фильтрация по имени файла
        .map { it.absolutePath } // Преобразование результатов в абсолютные пути
        .toList() // Сбор результатов в список
}