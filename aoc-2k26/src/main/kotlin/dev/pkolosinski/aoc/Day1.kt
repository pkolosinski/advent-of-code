package dev.pkolosinski.aoc

/**
 * Calculates the product of 3 most or least common numbers in the input.
 */
fun day1Solution(input: String, ascOrder: Boolean = false): Int = input.lines()
    .map { it.toInt() }
    .groupingBy { it }
    .eachCount()
    .entries
    .sortedBy { (_, v) -> if (ascOrder) v else -v }
    .take(3)
    .map { (k, _) -> k }
    .reduce { prod, i -> prod * i }
