package day02

import println
import readInput

fun main() {
    val path = "roygbv"

    fun countMoves(prev: Int, next: Int): Int {
        if (prev == next) return 6
        if (next < prev) {
            return 6 - (prev - next)
        }
        return next - prev
    }

    fun part1(input: String): Int {
        var result = 0
        var lastIndex = 0
        input.forEach {
            val currentIndex = path.indexOf(it)
            result += countMoves(lastIndex, currentIndex)
            lastIndex = currentIndex
        }
        return result
    }

    fun part2(input: String): Int {
        val indexOfR = input.indexOf('r')
        var remainingInput = input.removeRange(startIndex = indexOfR, endIndex = indexOfR + 1)
        var newPath = "r"
        while (remainingInput.isNotEmpty()) {
            val prev = path.indexOf(newPath.last())
            val farthest = remainingInput.map { it to countMoves(prev, path.indexOf(it)) }.maxBy { it.second }
            val farthestIndex = remainingInput.indexOf(farthest.first)
            newPath += remainingInput[farthestIndex]
            remainingInput = remainingInput.removeRange(farthestIndex, farthestIndex + 1)
        }
        return part1(newPath)
    }

    // Read the input from the `src/Day02.txt` file.
    val input = readInput("day02/Day02").first()
    part1(input).println()
    part2(input).println()
}
