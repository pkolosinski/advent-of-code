package dev.pkolosinski.aoc

fun getResourceAsText(path: String): String {
    val stream = object {}.javaClass.getResourceAsStream("/$path")
        ?: error("Resource not found: $path")
    return stream.bufferedReader().use { it.readText() }
}