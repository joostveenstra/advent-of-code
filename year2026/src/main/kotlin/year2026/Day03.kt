package year2026

import framework.Context
import framework.Day
import util.*

class Day03(context: Context) : Day by context {
    val grid = lines.toGrid { it == '#' }
    val trees = grid.findPoints(true)

    fun isTree(p: Point) = grid.getOrNull(p) ?: false

    fun squares(rotated: Boolean) = trees.pairs().count { [a, b] ->
        val d = (b - a)
        val orthogonal = d.turnRight()
        d.x > 0 && (rotated || d.y == 0) && isTree(a + orthogonal) && isTree(b + orthogonal)
    }

    fun part1() = squares(false)
    fun part2() = squares(true)
}