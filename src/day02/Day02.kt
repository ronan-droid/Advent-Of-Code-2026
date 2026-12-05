package day02

import println
import readInput

fun main() {
    fun part1(input: List<String>): Int = input.size

    fun part2(input: List<String>): Int = input.size

    // Read the input from the `src/Day02.txt` file.
    val input = readInput("day02/Day02")
    part1(input).println()
    part2(input).println()
}
