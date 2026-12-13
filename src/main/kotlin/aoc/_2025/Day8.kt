package aoc._2025

import aoc.Day
import kotlin.math.pow
import kotlin.math.sqrt

class Day8 : Day(8) {

    override fun partOne(): Any {
        val junctionBoxes =
            inputList.map { Point(it.split(',')[0].toInt(), it.split(',')[1].toInt(), it.split(',')[2].toInt()) }

        val distanceMap = mutableMapOf<Double, Pair<Point, Point>>()
        for ((i, element) in junctionBoxes.withIndex()) {
            for (j in i + 1 until junctionBoxes.size) {
                val a = element;
                val b = junctionBoxes[j];

                distanceMap[a.distanceTo(b)] = Pair(a, b)
            }
        }
        distanceMap.toSortedMap()

        return -1
    }

    override fun partTwo(): Any {
        return -1
    }


    data class Point(val x: Int, val y: Int, val z: Int) {
        fun distanceTo(other: Point): Double {
            return sqrt(
                (this.x - other.x).toDouble().pow(2) + (this.y - other.y).toDouble()
                    .pow(2) + (this.z - other.z).toDouble().pow(2)
            )
        }
    }
}
