package day04

import println
import readInput

fun main() {

    val colors = listOf('r', 'o', 'y', 'g', 'b', 'v')

    fun String.matches(other: String): Boolean {
        return zip(other).all { (a, b) -> a == b || a == '?' || b == '?' }
    }

    fun part1(input: List<String>): Int = input.map { barcode ->
        (1..barcode.length).forEach instructionSize@{ instructionSize ->
            var instruction = barcode.substring(0, instructionSize)
            val chunkedBarcode = barcode.chunked(instructionSize)

            if (chunkedBarcode.all { instruction.matches(it) }) {
                loop@ while (instruction.contains('?')) {
                    colors.forEach { color ->
                        if (chunkedBarcode.all { instruction.replaceFirst('?', color).matches(it) }) {
                            instruction = instruction.replaceFirst('?', color)
                            continue@loop
                        }
                    }
                    return@instructionSize
                }
                return@map instructionSize
            }
        }
        return@map 0
    }.sum()


    fun part2(input: List<String>): Int = part1(listOf(input.joinToString("")))

    // Read the input from the `src/Day04.txt` file.
    val input = readInput("day04/Day04")
    part1(input).println()
    part2(input).println()
}
