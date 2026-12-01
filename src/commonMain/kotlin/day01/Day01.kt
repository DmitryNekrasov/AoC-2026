package day01

import kodvent.collections.increment

class Day01 {
    fun solve(input: List<Int>): List<Int> {
        val counts = HashMap<Int, Int>()
        for (item in input) {
            counts.increment(item)
        }
        val sorted = counts.entries.sortedBy { it.value }
        return listOf(sorted.takeLast(3), sorted.take(3))
            .map { it.fold(1) { acc, entry -> acc * entry.key } }
    }
}
