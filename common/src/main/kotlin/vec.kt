package com.adventofcode.common.utils

data class Vec(val x: Int, val y: Int)

data class Vec3d(val x: Double, val y: Double, val z: Double)

operator fun Vec.plus(o: Vec) = Vec(x + o.x, y + o.y)
operator fun Vec.minus(o: Vec) = Vec(x - o.x, y - o.y)
operator fun Vec.times(n: Int) = Vec(x * n, y * n)


typealias CharGrid = Map<Vec, Char>

fun generateGrid(input: List<String>): CharGrid =
    input.flatMapIndexed { y, line ->
        line.mapIndexed { x, ch -> Vec(x, y) to ch.lowercaseChar() }
    }.toMap()

fun Day<CharGrid, *>.inputGrid() = input { generateGrid(it) }

fun CharGrid.isAt(pos: Vec, char: Char) = this[pos] == char