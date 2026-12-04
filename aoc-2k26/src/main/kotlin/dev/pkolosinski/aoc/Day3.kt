package dev.pkolosinski.aoc

private const val treeSymbol = '#'

object Day3 {
    fun task1Solution(input: String, rotated: Boolean = false): Int {
        val treeColsByRow: Map<Int, List<Int>> = input.lines().mapIndexed { row, line ->
            row to line.mapIndexedNotNull { col, char -> if (char == treeSymbol) col else null }
        }
            .filter { (row, cols) -> cols.isNotEmpty() }
            .toMap()

        return treeColsByRow.map { (row, cols) ->
            cols.withIndex().sumOf { (i, current) ->
                cols.drop(i + 1).count { next ->
                    treeColsByRow.containsSquareDefinedBy(topLeft = row to current, topRight = row to next)
                }
            }
        }.sum()
    }

    private fun Map<Int, List<Int>>.containsSquareDefinedBy(topLeft: Pair<Int, Int>, topRight: Pair<Int, Int>): Boolean {
        val length = topRight.second - topLeft.second
        return get(topLeft.first + length)?.containsAll(listOf(topLeft.second, topRight.second)) ?: false
    }
}
