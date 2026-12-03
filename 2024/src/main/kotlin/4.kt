package com.adventofcode.year

import com.adventofcode.common.utils.CharGrid
import com.adventofcode.common.utils.Vec
import com.adventofcode.common.utils.day
import com.adventofcode.common.utils.generateGrid
import com.adventofcode.common.utils.inputGrid
import com.adventofcode.common.utils.isAt
import com.adventofcode.common.utils.plus
import com.adventofcode.common.utils.times
import kotlin.collections.forEachIndexed

fun main() = day<CharGrid, Int>(2024, 4) {
    inputGrid()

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