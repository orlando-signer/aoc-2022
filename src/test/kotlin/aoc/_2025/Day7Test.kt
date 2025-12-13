package aoc._2025

import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe

class Day7Test : FunSpec({

    val day = Day7()

    test("testPartOne") {
        day.partOne().shouldBe(21L)
    }

    test("testPartTwo") {
        day.partTwo().shouldBe(40L)
    }
})
