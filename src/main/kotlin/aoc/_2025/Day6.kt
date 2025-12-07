package aoc._2025

import aoc.Day
import java.util.function.BiFunction

class Day6 : Day(6) {

    override fun partOne(): Any {
        val worksheet =
            inputList.map { it.split(" ") }.map { it.map { it.trim() }.filter { it.isNotEmpty() }.map { it } }

        var sum = 0L
        worksheet.first().forEachIndexed { problem, _ ->
            run {
                val op = operation(worksheet.last()[problem])
                sum += worksheet.dropLast(1).map { it[problem] }.map { it.toLong() }
                    .reduce { acc, value -> op.apply(acc, value) }
            }
        }
        return sum
    }

    private fun operation(op: String): BiFunction<Long, Long, Long> {
        return when (op) {
            "+" -> BiFunction { a, b -> a + b }
            "*" -> BiFunction { a, b -> a * b }
            else -> throw IllegalArgumentException("Unknown operation $op")
        }
    }

    override fun partTwo(): Any {
        val problems = inputList.map { "$it       " }

        var sum = 0L
        var op = BiFunction<Long, Long, Long> { _, _ -> -1 }
        var numbers = mutableListOf<String>()
        for (i in 0 until problems.first().length) {
            val col = problems.map { it[i] }

            if (col.all { it.isWhitespace() }) {
                if (numbers.isEmpty()) {
                    break
                }
                sum += numbers.map { it.toLong() }.reduce { acc, value -> op.apply(acc, value) }
                op = BiFunction<Long, Long, Long> { _, _ -> -1 }
                numbers = mutableListOf()
            } else {
                if (!col.last().isWhitespace()) {
                    op = operation(col.last().toString())
                }
                numbers += col.dropLast(1).filter { !it.isWhitespace() }.joinToString(separator = "")
            }
        }
        return sum
    }

}
