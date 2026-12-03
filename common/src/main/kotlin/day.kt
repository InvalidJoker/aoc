package com.adventofcode.common.utils

import com.github.ajalt.mordant.rendering.AnsiLevel
import com.github.ajalt.mordant.terminal.Terminal
import com.github.ajalt.mordant.rendering.TextColors.*

private val term = Terminal(AnsiLevel.TRUECOLOR)

private fun ok(msg: String) =
    term.println("${brightGreen("OK")}     $msg")

private fun fail(msg: String) =
    term.println("${brightRed("FAIL")}   $msg")

private fun info(msg: String) =
    term.println("${cyan("INFO")}   $msg")

private fun result(msg: String) =
    term.println("${brightMagenta("RESULT")} $msg")

inline fun <reified I, reified O> day(year: Int, day: Int, builder: Day<I, O>.() -> Unit) =
    Day<I, O>(year, day).apply(builder).run()


class Day<I, O> @PublishedApi internal constructor(val year: Int, val day: Int) {

    private var _mapper: ((List<String>) -> I)? = null

    private val parts = arrayOfNulls<Pair<(I) -> O, O>>(2)

    fun part(part: Int, testValue: O, block: (I) -> O) {
        if (part !in 1..2) error("Invalid part")
        if (parts[part - 1] != null) error("Part $part already exists!")
        parts[part - 1] = block to testValue
    }

    fun input(block: (List<String>) -> I) {
        _mapper = block
    }

    private fun resName(prefix: String, part: Int?) =
        "$year/$prefix${day.toString().padStart(2, '0')}${part?.let { "_$it" } ?: ""}.txt"

    private fun load(prefix: String, part: Int): I {
        val cl = Thread.currentThread().contextClassLoader
        val specific = resName(prefix, part)
        val fallback = resName(prefix, null)
        val url = cl.getResource(specific) ?: cl.getResource(fallback)
        ?: error("Neither '$specific' nor '$fallback' found on classpath")
        return _mapper!!(url.readText().lines())
    }

    private fun runPart(part: Int, block: (I) -> O, expected: O) {
        val computedTest = block(load("T", part))
        if (computedTest == expected) {
            ok("Part $part test passed")
            result("Part $part: ${block(load("", part))}")
        } else {
            fail("Part $part test failed: expected $expected but got $computedTest")
        }
        term.println()
    }

    @Suppress("UNCHECKED_CAST")
    fun run() {
        if (_mapper == null) _mapper = { it as I }

        info("Day $day ($year)")
        term.println()

        parts.forEachIndexed { i, p ->
            if (p == null) {
                info("Skipping Part ${i + 1}")
                term.println()
            } else {
                runPart(i + 1, p.first, p.second)
            }
        }
    }
}