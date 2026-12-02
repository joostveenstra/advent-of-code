package year2026

import framework.Context
import framework.Day

class Day02(context: Context) : Day by context {
    val robot = input.map { it.translate() }
    val sorted = robot.sortedByDescending { (it - 1).mod(6) }

    fun Char.translate() = when (this) {
        'r' -> 0
        'o' -> 1
        'y' -> 2
        'g' -> 3
        'b' -> 4
        'v' -> 5
        else -> error("Invalid character '$this'")
    }

    fun List<Int>.traverse() = fold(0) { position, waypoint ->
        position + (waypoint - position - 1).mod(6) + 1
    }
    
    fun part1() = robot.traverse()
    fun part2() = sorted.traverse()
}