package aoc._2025

import aoc.Day

class Day7 : Day(7) {

    override fun partOne(): Any {
        val diagram = inputList.map { it.toCharArray() }
        var splits = 0
        diagram.drop(1).forEachIndexed { row, line ->
            run {
                line.forEachIndexed { col, value ->
                    run {
                        if (value == '.' && diagram[row][col] == 'S') {
                            line[col] = '|'
                        } else if (value == '.' && diagram[row][col] == '|') {
                            line[col] = '|'
                        } else if (value == '^' && diagram[row][col] == '|') {
                            line[col - 1] = '|'
                            line[col + 1] = '|'
                            splits++
                        }
                    }
                }
            }
        }
        return splits
    }

    override fun partTwo(): Any {
        val diagram = inputList.map { it.toCharArray() }
        val particlePaths = Array(inputList.size) { LongArray(inputList.first().length) { 0L } }

        diagram.forEachIndexed { row, line ->
            run {
                line.forEachIndexed { col, value ->
                    run {
                        if (value == 'S') {
                            particlePaths[row][col] = 1
                        } else if (value == '.' && row > 0 && (col == 0 || col > 0 && diagram[row][col - 1] != '^')) {
                            particlePaths[row][col] = particlePaths[row - 1][col]
                        } else if (value == '^') {
                            particlePaths[row][col - 1] = particlePaths[row - 1][col] + 1
                            particlePaths[row][col + 1] = particlePaths[row - 1][col] + 1
                        }
                    }
                }
            }
        }
        return particlePaths.last().sum()
    }
}
