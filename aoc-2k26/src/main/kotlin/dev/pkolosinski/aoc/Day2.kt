package dev.pkolosinski.aoc

private const val pattern = "roygbv"

object Day2 {
    fun task1Solution(input: String): Int =
        "r$input".subSequence(0, input.length)
            .mapIndexed { index, curr ->
                val next = input[index]
                calculateDistanceBetween(curr, next)
            }
            .sum()

    fun task2Solution(input: String): Int = "r$input".groupingBy { it }
        .eachCount()
        .orderedByGreatestDistance()
        .toList()
        .map { (char, count) -> char to 6 * (count - 1) }
        .reduce { (prev, prevDist), (next, nextDist) ->
            val dist = calculateDistanceBetween(prev, next)
            next to (prevDist + dist + nextDist)
        }
        .second

    private fun Map<Char, Int>.orderedByGreatestDistance(): Map<Char, Int> =
        (1..<size).fold(listOf(keys.first())) { ordered, _ ->
            val remaining = keys - ordered.toSet()
            ordered + remaining.maxBy { calculateDistanceBetween(ordered.last(), it) }
        }
            .associateWith { getValue(it) }

    private fun calculateDistanceBetween(curr: Char, next: Char): Int =
        (pattern.indexOf(next) - pattern.indexOf(curr))
            .mod(6)
            .takeIf { it > 0 } ?: 6
}
