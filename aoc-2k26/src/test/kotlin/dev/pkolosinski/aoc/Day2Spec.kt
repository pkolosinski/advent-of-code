package dev.pkolosinski.aoc

import io.kotest.core.spec.style.FunSpec
import io.kotest.datatest.withTests
import io.kotest.matchers.shouldBe

internal class Day2Spec : FunSpec({
    context("task 1") {
        withTests(
            nameFn = { (input, _) -> "verify solution for input: $input" },
            "obbvb" to 16,
            "roygbv" to 11,
            "vbgyor" to 30,
            "vvvvvv" to 35,
        ) { (input, expected) ->
            Day2.task1Solution(input) shouldBe expected
        }

        test("get solution for real input") {
            val input = getResourceAsText("day2.txt")
            val result = Day2.task1Solution(input)
            println(result)
        }
    }

    context("task 2") {
        withTests(
            nameFn = { (input, _) -> "verify solution for input: $input" },
            "rybryb" to 32,
            "vrvbvg" to 33,
            "groovyyoyo" to 55,
            "roygbvroygbvroygbv" to 103,
        ) { (input, expected) ->
            Day2.task2Solution(input) shouldBe expected
        }

        test("get solution for real input") {
            val input = getResourceAsText("day2.txt")
            val result = Day2.task2Solution(input)
            println(result)
        }
    }
})