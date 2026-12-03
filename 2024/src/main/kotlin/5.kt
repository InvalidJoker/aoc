package com.adventofcode.year

import com.adventofcode.common.utils.day

data class Book(
    val orderingRules: Set<Pair<Int, Int>>,
    val updatePages: List<List<Int>>
)

fun main() = day<Book, Int>(2024, 5) {
    input { lines ->
        val rules = lines.filter { '|' in it }
            .map { it.split('|').let { (a, b) -> a.toInt() to b.toInt() } }
            .toSet()
        val updates = lines.filter { ',' in it }
            .map { it.split(',').map(String::toInt) }
        Book(rules, updates)
    }


    part(1, 143) { input ->
        var count = 0

        input.updatePages.forEach { pageNumbers ->
            // 47|53 heißt: Wenn ein Update beide Seiten 47 und 53 enthält, muss 47 irgendwo vor 53 stehen

            if (!input.orderingRules.filter { rule ->
                rule.first in pageNumbers && rule.second in pageNumbers
            }.all { (a, b) -> pageNumbers.indexOf(a) < pageNumbers.indexOf(b) }) return@forEach

            val half = pageNumbers[pageNumbers.size / 2]

            count += half
        }

        count
    }

    part(2, 123) { input ->
        var count = 0

        input.updatePages.forEach { pageNumbers ->
            val rulesHere = input.orderingRules.filter { rule ->
                rule.first in pageNumbers && rule.second in pageNumbers
            }

            if (rulesHere.all { (a, b) -> pageNumbers.indexOf(a) < pageNumbers.indexOf(b) }) return@forEach

            val comperator = Comparator<Int> { a, b ->
                val rulesForA = rulesHere.filter { it.first == a || it.second == a }
                val rulesForB = rulesHere.filter { it.first == b || it.second == b }

                if (rulesForA.isEmpty() && rulesForB.isEmpty()) {
                    0
                } else if (rulesForA.isEmpty()) {
                    1
                } else if (rulesForB.isEmpty()) {
                    -1
                } else {
                    val aBeforeB = rulesForA.any { it.second == b }
                    val bBeforeA = rulesForB.any { it.second == a }

                    when {
                        aBeforeB && !bBeforeA -> -1
                        !aBeforeB && bBeforeA -> 1
                        else -> 0
                    }
                }
            }

            val sorted = pageNumbers.sortedWith(comperator)

            val half = sorted[sorted.size / 2]
            count += half
        }

        count
    }

}
