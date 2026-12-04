package dev.pkolosinski.aoc

import io.kotest.core.spec.style.FunSpec
import io.kotest.datatest.withTests
import io.kotest.matchers.shouldBe

internal class Day3Spec : FunSpec({
    context("task 1") {
        withTests(
            nameFn = { (input, _) -> "verify solution for input: $input" },
            """
                #...#
                .....
                .....
                .....
                #...#
            """.trimIndent() to 1,
            """
                .#..#
                .....
                .....
                .#..#
                .....
            """.trimIndent() to 1,
            """
                .....
                .....
                .##..
                .##..
                .....
            """.trimIndent() to 1,
            """
                #.###
                .##.#
                ##.##
                .#.#.
                .##.#
            """.trimIndent() to 1,
            """
                #..#
                .##.
                .##.
                #..#
            """.trimIndent() to 2,
            """
                #...#
                .....
                ..#.#
                .....
                #.#.#
            """.trimIndent() to 2,
            """
                #...#..
                .......
                ..#...#
                .......
                #...#..
                .......
                ..#...#
            """.trimIndent() to 2,
            """
                .##..
                .##.#
                .....
                #.##.
                ..##.
            """.trimIndent() to 2,
            """
                #.#.#
                .....
                #.#.#
                .....
                #.#.#
            """.trimIndent() to 5,
            """
                #####
                #####
                #####
                #####
                #####
            """.trimIndent() to 30,
        ) { (input, expected) ->
            Day3.task1Solution(input) shouldBe expected
        }

        test("get solution for real input") {
            val input = getResourceAsText("day3.txt")
            val result = Day3.task1Solution(input)
            println(result)
        }
    }

    context("task 2") {
        withTests(
            nameFn = { (input, _) -> "verify solution for input: $input" },
            """
                #...#
                .....
                .....
                .....
                #...#
            """.trimIndent() to 1,
            """
                .#...
                ....#
                .....
                #....
                ...#.
            """.trimIndent() to 1,
            """
                ..#..
                .....
                #...#
                .....
                ..#..
            """.trimIndent() to 1,
            """
                ....#..
                .......
                #......
                .......
                ......#
                .......
                ..#....
            """.trimIndent() to 1,
            """
                #..#..#
                .......
                .......
                #..#..#
                .......
                .......
                #..#..#
            """.trimIndent() to 6,
            """
                ..#....
                ....#..
                .#....#
                ...#...
                #....#.
                ..#....
                ....#..
            """.trimIndent() to 6,
            """
                #.###
                .##.#
                ##.##
                .#.#.
                .##.#
            """.trimIndent() to 5,
            """
                #######
                #######
                #######
                #######
                #######
                #######
                #######
            """.trimIndent() to 196,
        ) { (input, expected) ->
            Day3.task1Solution(input, rotated = true) shouldBe expected
        }

        test("get solution for real input") {
            val input = getResourceAsText("day3.txt")
            val result = Day3.task1Solution(input, rotated = true)
            println(result)
        }
    }
})