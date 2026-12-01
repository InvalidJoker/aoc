package com.adventofcode.year

import com.adventofcode.common.utils.day
import kotlin.math.abs

data class Point2D(val x: Long, val y: Long)

fun main() = day<List<Point2D>, Long>(2025, 9) {
    input {
        it.map { line ->
            val (x, y) = line.split(",").map { it.toLong() }
            Point2D(x, y)
        }
    }

    part(1, 50) { points ->
        var maxArea = 0L

        for (i in points.indices) {
            val (x1, y1) = points[i]
            for (j in i + 1 until points.size) {
                val (x2, y2) = points[j]
                val area = abs(x1 - x2) * abs(y1 - y2)
                if (area > maxArea) {
                    maxArea = area
                }
            }
        }

        maxArea
    }
}