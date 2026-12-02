package com.adventofcode.year

import com.adventofcode.common.utils.Vec
import com.adventofcode.common.utils.day
import kotlin.collections.forEachIndexed

/*
horizontal, vertical, diagonal, written backwards, or even overlapping other words

 */

//val valid = listOf<Char>('x', 'm', 'a', 's')


//fun main() = day<List<Map<Int, Char>>, Int>(2024, 4) {
fun main() = day<Map<Vec, Char> , Int>(2024, 4) {
    input {
        /*it.map {
            val indexed = mutableMapOf<Int, Char>()

            it.toCharArray().forEachIndexed { i, c ->
                indexed[i] = if (c in valid) c else '.'
            }

            indexed
        }*/
        generateGrid(it)
    }

    part(1, 18) { input ->

        var count = 0

        // forward, backwards, upwards, downwards

        val xes = input.filterValues { it == 'x' }

        xes.forEach {
            val pos = it.key
            val x = pos.x
            val y = pos.y

            //forward
            if (
                input.isAt(Vec(x + 1, y), 'm') &&
                input.isAt(Vec(x + 2, y), 'a') &&
                input.isAt(Vec(x + 3, y), 's')
                ) {
                count++
            }

            //backward
            if (
                input.isAt(Vec(x - 1, y), 'm') &&
                input.isAt(Vec(x - 2, y), 'a') &&
                input.isAt(Vec(x - 3, y), 's')
            ) {
                count++
            }

            // up
            if (
                input.isAt(Vec(x, y + 1), 'm') &&
                input.isAt(Vec(x, y + 2), 'a') &&
                input.isAt(Vec(x, y + 3), 's')
            ) {
                count++
            }

            // down
            if (
                input.isAt(Vec(x, y - 1), 'm') &&
                input.isAt(Vec(x, y - 2), 'a') &&
                input.isAt(Vec(x, y - 3), 's')
            ) {
                count++
            }

            // diagonal down right
            if (
                input.isAt(Vec(x + 1, y + 1), 'm') &&
                input.isAt(Vec(x + 2, y + 2), 'a') &&
                input.isAt(Vec(x + 3, y + 3), 's')
            ) {
                count++
            }

            // diagonal up left
            if (
                input.isAt(Vec(x - 1, y - 1), 'm') &&
                input.isAt(Vec(x - 2, y - 2), 'a') &&
                input.isAt(Vec(x - 3, y - 3), 's')
            ) {
                count++
            }

            // diagnol down left
            if (
                input.isAt(Vec(x + 1, y - 1), 'm') &&
                input.isAt(Vec(x + 2, y - 2), 'a') &&
                input.isAt(Vec(x + 3, y - 3), 's')
            ) {
                count++
            }

            // diagnol up right
            if (
                input.isAt(Vec(x - 1, y + 1), 'm') &&
                input.isAt(Vec(x - 2, y + 2), 'a') &&
                input.isAt(Vec(x - 3, y + 3), 's')
            ) {
                count++
            }
        }

        count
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