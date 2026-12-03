package com.adventofcode.year

import com.adventofcode.common.utils.CharGrid
import com.adventofcode.common.utils.Vec
import com.adventofcode.common.utils.day
import com.adventofcode.common.utils.inputGrid
import com.adventofcode.common.utils.minus
import com.adventofcode.common.utils.plus

fun main() = day<CharGrid, Int>(2026, 3) {
    inputGrid()

    /*
    OK     Part 1 test passed
RESULT Part 1: 374

OK     Part 2 test passed
RESULT Part 2: 1920
     */

    part(1, 5) { input ->
        val walls = input.filterValues { it == '#' }.keys
        val maxX = walls.maxOf { it.x }
        val maxY = walls.maxOf { it.y }

        fun isSquare(corner: Vec, size: Int) =
            corner + Vec(size, 0) in walls
                    && corner + Vec(0, size) in walls
                    && corner + Vec(size, size) in walls

        walls.sumOf { corner ->
            val maxSize = minOf(maxX - corner.x, maxY - corner.y)
            (1..maxSize).count { size -> isSquare(corner, size) }
        }
    }
    part(2, 6) { input ->
        val walls = input.filterValues { it == '#' }.keys

        fun isSquare(a: Vec, b: Vec): Boolean {
            val dx = b.x - a.x
            val dy = b.y - a.y
            if (dx <= 0 || dy < 0) return false
            val turn = Vec(-dy, dx)
            return a + turn in walls && b + turn in walls
        }

        walls.sumOf { a -> walls.count { b -> isSquare(a, b) } }
    }
}