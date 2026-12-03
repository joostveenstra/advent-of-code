package year2021

import framework.Context
import framework.Day
import util.allIntsSigned

class Day17(context: Context) : Day by context {
    data class TargetArea(val left: Int, val right: Int, val bottom: Int, val top: Int)

    val target = input.allIntsSigned().toList().let { (l, r, b, t) -> TargetArea(l, r, b, t) }

    fun part1() = with(target) {
        val velocity = -(bottom + 1)
        velocity * (velocity + 1) / 2
    }

    fun part2() = 0
}