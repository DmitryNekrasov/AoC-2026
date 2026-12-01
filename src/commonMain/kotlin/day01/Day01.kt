package day01

import kodvent.collections.increment

class Day01 {
    fun part1(input: List<Int>): Int {
        val counts = HashMap<Int, Int>()
        for (item in input) {
            counts.increment(item)
        }
        return counts.entries.sortedBy { it.value }.takeLast(3).fold(1) { acc, entry -> acc * entry.key }
    }

    fun part2(input: List<Int>): Int {
        return input.size * 10
    }
}
