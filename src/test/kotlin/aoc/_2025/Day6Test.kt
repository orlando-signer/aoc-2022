package aoc._2025

import io.kotest.core.spec.style.FunSpec
import io.kotest.matchers.shouldBe

class Day6Test : FunSpec({

    val day = Day6()

    test("testPartOne") {
        day.partOne().shouldBe(4277556)
    }

    test("testPartTwo") {
        day.partTwo().shouldBe(3263827)
    }
})
