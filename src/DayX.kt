fun main() {
    fun part1(input: List<String>): Int = input.size

    fun part2(input: List<String>): Int = input.size

    // Read the input from the `src/DayX.txt` file.
    val input = readInput("dayX/DayX")
    part1(input).println()
    part2(input).println()
}
