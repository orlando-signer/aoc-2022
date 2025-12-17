package aoc._2025

import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe

class Day8Test : FunSpec({

    val day = Day8()

    test("testPartOne") {
        day.partOne().shouldBe(40)
    }

    test("testPartTwo") {
        day.partTwo().shouldBe(TODO("Set value from example 2"))
    }
})
