package day01

import println
import readInput

fun main() {
    fun findAndMultiplyFirstThreeIds(
        idList: List<String>,
        comparator: Comparator<in Map.Entry<Int, Int>>,
    ): Long {
        val idsByCount = idList.groupingBy { it.toInt() }.eachCount()
        return idsByCount.entries
            .sortedWith(comparator)
            .map { it.key }
            .take(3)
            .fold(1L) { acc, i -> acc * i }
    }

    fun part1(input: List<String>): Long = findAndMultiplyFirstThreeIds(input, compareByDescending { it.value })

    fun part2(input: List<String>): Long = findAndMultiplyFirstThreeIds(input, compareBy { it.value })

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("day01/Day01")
    part1(input).println()
    part2(input).println()
}
