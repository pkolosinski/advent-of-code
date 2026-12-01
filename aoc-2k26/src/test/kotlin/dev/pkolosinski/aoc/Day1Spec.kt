package dev.pkolosinski.aoc

import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe

internal class Day1Spec : FunSpec({
    context("task 1") {
        test("verify example input") {
            val input = getResourceAsText("day1_example.txt")
            day1Solution(input) shouldBe 186276
        }

        test("calculate product of 3 most common numbers") {
            val input = getResourceAsText("day1.txt")
            val result = day1Solution(input)
            println(result)
        }
    }

    context("task 2") {
        test("verify example input") {
            val input = getResourceAsText("day1_example.txt")
            day1Solution(input, ascOrder = true) shouldBe 193050
        }

        test("calculate product of 3 least common numbers") {
            val input = getResourceAsText("day1.txt")
            val result = day1Solution(input, ascOrder = true)
            println(result)
        }
    }
})