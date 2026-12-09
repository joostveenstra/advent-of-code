package year2026

import framework.Context
import framework.Day
import util.dequeOf
import util.drain

class Day05(context: Context) : Day by context {
    val buttons = input.split(' ').map(::parseButton)

    fun parseButton(s: String): (Int) -> Int = when {
        s == "[oct]" -> { n -> n.toString(8).toInt() }
        s == "[bksp]" -> { n -> n / 10 }
        s.startsWith("[*") -> { n -> n * s[2].digitToInt() }
        s.startsWith("[/") -> { n -> n / s[2].digitToInt() }
        s.contains("->") -> { n -> n.toString().replace(s[1], s[4]).toInt() }
        else -> { n -> n * 10 + s[1].digitToInt() }
    }

    fun sum(limit: Int): Int {
        val numbers = mutableSetOf(0)
        val queue = dequeOf(0 to 0)

        queue.drain { [number, presses] ->
            if (presses < limit) {
                buttons.forEach { b ->
                    val next = b(number)
                    if (next < 10000 && numbers.add(next))
                        queue.add(next to presses + 1)
                }
            }
        }

        return numbers.sum()
    }

    fun part1() = sum(3)
    fun part2() = sum(1000)
}