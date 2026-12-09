package day03

import println
import readInput

fun main() {

    data class Point(val row: Int, val column: Int)

    fun mapToSet(input: List<String>): Set<Point> {
        return input.flatMapIndexed { rowIndex, line ->
            line.withIndex().filter { it.value == '#' }.map { Point(rowIndex, it.index) }
        }.toSet()
    }

    fun part1(input: List<String>): Int {
        var result = 0
        val trees = mapToSet(input)
        trees.forEach { a ->
            val rowCandidates = trees.filter { it.row == a.row && it.column > a.column }
            rowCandidates.forEach { b ->
                val distance = b.column - a.column
                val d = trees.firstOrNull { it.column == a.column && it.row == b.row + distance } ?: return@forEach
                val c = trees.firstOrNull { it.column == b.column && it.row == a.row + distance } ?: return@forEach
                result++
            }
        }
        return result
    }

    fun part2(input: List<String>): Int {
        var result = 0
        val trees = mapToSet(input)
        trees.forEach { a ->
            val candidates = trees.filter { it.row >= a.row && it.column > a.column }
            candidates.forEach { b ->
                val columnDistance = b.column - a.column
                val rowDistance = b.row - a.row
                val d = trees.firstOrNull { it.column == a.column - rowDistance && it.row == a.row + columnDistance } ?: return@forEach
                val c = trees.firstOrNull { it.column == d.column + columnDistance && it.row == d.row + rowDistance } ?: return@forEach
                result++
            }
        }
        return result
    }


    // Read the input from the `src/Day03.txt` file.
    val input = readInput("day03/Day03")
    part1(input).println()
    part2(input).println()
}
