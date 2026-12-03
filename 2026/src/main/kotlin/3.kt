package com.adventofcode.year

import com.adventofcode.common.utils.CharGrid
import com.adventofcode.common.utils.Vec
import com.adventofcode.common.utils.day
import com.adventofcode.common.utils.inputGrid
import com.adventofcode.common.utils.plus

fun main() = day<CharGrid, Int>(2026, 3) {
    inputGrid()

    part(1, 5) { input ->
        // find any squares & deduplicate (never a sequare double)

        // always 4 vecs
        val squares = mutableSetOf<List<Vec>>()

        val maxDepth = input.keys.maxOf { it.y }
        val maxWidth = input.keys.maxOf { it.x }

        input.filter { (_, char) -> char == '#' }.forEach { (basePos, _) ->
            for (size in 1..minOf(maxWidth, maxDepth)) {
                val square = listOf(
                    basePos,
                    basePos + Vec(size, 0),
                    basePos + Vec(0, size),
                    basePos + Vec(size, size)
                )
                if (square.all { input[it] == '#' } && !squares.any { it.toSet() == square.toSet() }) {
                    squares.add(square)
                }
            }
        }

        squares.size
    }

}