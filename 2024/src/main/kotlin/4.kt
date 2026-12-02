package com.adventofcode.year

import com.adventofcode.common.utils.Vec
import com.adventofcode.common.utils.day
import com.adventofcode.common.utils.plus
import com.adventofcode.common.utils.times
import kotlin.collections.forEachIndexed

fun main() = day<Map<Vec, Char> , Int>(2024, 4) {
    input {
        generateGrid(it)
    }

    part(1, 18) { input ->
        val dirs = listOf(
            Vec(1, 0), Vec(-1, 0), Vec(0, 1), Vec(0, -1),
            Vec(1, 1), Vec(-1, -1), Vec(1, -1), Vec(-1, 1)
        )

        input.filterValues { it == 'x' }.keys.sumOf { pos ->
            dirs.count { d ->
                "mas".withIndex().all { (i, c) ->
                    input.isAt(pos + d * (i + 1), c)
                }
            }
        }
    }

    part(2, 9) { input ->
        val ms = setOf('m', 's')

        input.filterValues { it == 'a' }.keys.count { (x, y) ->
            setOf(input[Vec(x - 1, y - 1)], input[Vec(x + 1, y + 1)]) == ms &&
                    setOf(input[Vec(x + 1, y - 1)], input[Vec(x - 1, y + 1)]) == ms
        }
    }
}

fun generateGrid(input: List<String>): Map<Vec, Char> =
    input.flatMapIndexed { y, line ->
        line.mapIndexed { x, ch -> Vec(x, y) to ch.lowercaseChar() }
    }.toMap()

fun Map<Vec, Char>.isAt(pos: Vec, char: Char) = this[pos] == char