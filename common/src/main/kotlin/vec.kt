package com.adventofcode.common.utils

data class Vec(val x: Int, val y: Int)

data class Vec3d(val x: Double, val y: Double, val z: Double)

operator fun Vec.plus(o: Vec) = Vec(x + o.x, y + o.y)
operator fun Vec.times(n: Int) = Vec(x * n, y * n)