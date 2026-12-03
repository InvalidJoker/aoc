package com.adventofcode.year

import com.adventofcode.common.utils.*

enum class Object {
    GUARD,
    OBJECT,
    FREE
}

enum class Direction(val symbol: Char) {
    UP('^'), RIGHT('>'), DOWN('v'), LEFT('<');

    fun next(): Direction = when (this) {
        UP -> RIGHT
        RIGHT -> DOWN
        DOWN -> LEFT
        LEFT -> UP
    }
}

fun main() = day<CharGrid, Int>(2024, 6) {
    inputGrid()

    part(1, 41) { input ->
        val initial = input.entries.first { it.value in Direction.entries.map { it.symbol } }
        var currentPos: Vec = initial.key
        var currentDir = Direction.entries.first { it.symbol == initial.value }

        val visited = mutableSetOf<Vec>()

        while (true) {
            val nextVec = when (currentDir) {
                Direction.UP -> Vec(0, -1)
                Direction.DOWN -> Vec(0, 1)
                Direction.LEFT -> Vec(-1, 0)
                Direction.RIGHT -> Vec(1, 0)
            }
            val next = currentPos + nextVec

            val nextChar = input[next] ?: break

            if (nextChar == '#') {
                currentDir = currentDir.next()
            } else {
                visited += next
                currentPos = next
            }
        }

        visited.size
    }

}