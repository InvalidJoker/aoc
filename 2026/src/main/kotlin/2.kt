package com.adventofcode.year

import com.adventofcode.common.utils.day

// red (r), orange (o), yellow (y), green (g), blue (b), and violet (v)
enum class Color(val code: Char) {
    RED('r'),
    ORANGE('o'),
    YELLOW('y'),
    GREEN('g'),
    BLUE('b'),
    VIOLET('v');
}

fun main() = day<List<Color>, Int>(2026, 2) {
    input { row ->
        row.first().toCharArray().map { c -> Color.entries.first { c == it.code } }
    }

    part(1, 16) {
        var current = Color.RED
        var dist = 0

        it.forEach { target ->
            val diff = (target.ordinal - current.ordinal).mod(6) // mod because not negative
            dist += if (diff == 0) 6 else diff
            current = target
        }

        dist
    }

    part(2, 25) {
        val available = it.toMutableList()
        var current = Color.RED
        var dist = 0

        while (available.isNotEmpty()) {
            val next = available.maxBy { c ->
                val d = (c.ordinal - current.ordinal).mod(6)
                if (d == 0) 6 else d
            }
            available.remove(next)
            dist += (next.ordinal - current.ordinal).mod(6).let { d -> if (d == 0) 6 else d }
            current = next
        }

        dist
    }

}