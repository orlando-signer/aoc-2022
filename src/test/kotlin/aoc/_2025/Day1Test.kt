package aoc._2025

import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe

class Day1Test : FunSpec({

    val day = Day1()

    test("testPartOne") {
        day.partOne().shouldBe(3)
    }

    test("testPartTwo") {
        day.partTwo().shouldBe(6)
    }
})
