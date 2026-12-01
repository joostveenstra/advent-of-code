package year2026

import framework.Context
import framework.Day
import util.allInts
import util.frequencies
import util.product

class Day01(context: Context) : Day by context {
    val ids = input.allInts()
    val sorted = ids.frequencies().entries.sortedBy { it.value }.map { it.key }
    
    fun part1() = sorted.takeLast(3).product()
    fun part2() = sorted.take(3).product()
}