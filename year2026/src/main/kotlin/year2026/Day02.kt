package year2026

import framework.Context
import framework.Day

class Day02(context: Context) : Day by context {
    val robot = ("r$input").map { it.translate() }

    fun Char.translate() = when (this) {
        'r' -> 0
        'o' -> 1
        'y' -> 2
        'g' -> 3
        'b' -> 4
        'v' -> 5
        else -> error("Invalid character '$this'")
    }
    
    fun part1() = robot.zipWithNext().sumOf { (from, to) -> (if (from < to) 0 else 6) + to - from }
    fun part2() = 6 * (robot.size - 1) - 5
}