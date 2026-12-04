package day04

class Day04 {
    fun minInstruction(s: String): Int {
        return -1
    }

    fun part1(input: List<String>): Int {
        return input.sumOf { minInstruction(it) }
    }

    fun part2(input: List<String>): Int {
        return input.size * 10
    }
}
