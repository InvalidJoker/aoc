package com.adventofcode.year

import com.adventofcode.common.utils.day

fun main() = day<Map<Int, Int>, Int>(2026, 1) {
    input {
        it.map { line -> line.toInt() }.groupingBy { number -> number }.eachCount()
    }

    part(1, 186276) {
        val top = it.entries.sortedByDescending { it.value }.take(3).map { it.key }

        top.reduce { acc, i -> acc * i }
    }

    part(2, 193050) {
        val least = it.entries.sortedBy { it.value }.take(3).map { it.key }

        least.reduce { acc, i -> acc * i }
    }
}