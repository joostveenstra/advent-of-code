package year2026

import framework.Context
import framework.Day

@OptIn(ExperimentalStdlibApi::class)
class Day04(context: Context) : Day by context {
    fun String.repeated(size: Int) = (0..<size).all { i ->
        (i..<length step size).asSequence().map(::get).filter { it != '?' }.allEqual()
    }

    fun String.instructions() = (1..<length).find { size -> repeated(size) } ?: length

    fun part1() = lines.sumOf { it.instructions() }
    fun part2() = lines.joinToString("").instructions()
}