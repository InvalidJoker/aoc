package com.adventofcode.year

import com.adventofcode.common.utils.day

fun main() = day<List<Int>, Int>(2026, 1) {
    input {
        it.map { line -> line.toInt() }
    }

    part(1, 186276) {
        val numbers = mutableMapOf<Int, Int>()

        it.forEach { number ->
            numbers[number] = numbers.getOrDefault(number, 0) + 1
        }

        val top = numbers.entries.sortedByDescending { it.value }.take(3).map { it.key }

        top.reduce { acc, i -> acc * i }
    }

    part(2, 193050) {
        val numbers = mutableMapOf<Int, Int>()

        it.forEach { number ->
            numbers[number] = numbers.getOrDefault(number, 0) + 1
        }

        val least = numbers.entries.sortedBy { it.value }.take(3).map { it.key }

        least.reduce { acc, i -> acc * i }
    }
}