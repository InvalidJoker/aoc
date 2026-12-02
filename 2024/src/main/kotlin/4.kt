package com.adventofcode.year

import com.adventofcode.common.utils.Vec
import com.adventofcode.common.utils.day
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
                    input.isAt(Vec(pos.x + d.x * (i + 1), pos.y + d.y * (i + 1)), c)
                }
            }
        }
    }


    part(2, 9) { input ->
        fun checkFirstArm(pos: Vec): Boolean {
            return (input.isAt(Vec(pos.x - 1, pos.y -1), 'm') && input.isAt(Vec(pos.x + 1, pos.y + 1), 's')) ||
                    (input.isAt(Vec(pos.x - 1, pos.y -1), 's') && input.isAt(Vec(pos.x + 1, pos.y + 1), 'm'))
        }

        fun checkSecondArm(pos: Vec): Boolean {
            return (input.isAt(Vec(pos.x + 1, pos.y - 1), 'm') && input.isAt(Vec(pos.x - 1, pos.y + 1), 's')) ||
                    (input.isAt(Vec(pos.x + 1, pos.y - 1), 's') && input.isAt(Vec(pos.x - 1, pos.y + 1), 'm'))
        }


        input.filterValues { it == 'a' }.keys.count { pos ->
            (checkFirstArm(pos) && checkSecondArm(pos))
        }
    }
}

fun generateGrid(input: List<String>): Map<Vec, Char> {
    val grid = mutableMapOf<Vec, Char>()
    
    input.forEachIndexed { line, lineString ->
        lineString.forEachIndexed { chIndex, ch ->
            grid[Vec(chIndex, line)] = ch.lowercaseChar()
        }
    }

    return grid
}

fun Map<Vec, Char>.isAt(pos: Vec, char: Char): Boolean {
    return this[pos] == char
}