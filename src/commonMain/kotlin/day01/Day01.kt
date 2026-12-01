package day01

import kodvent.collections.increment

class Day01 {
    fun solve(input: List<Int>): Pair<Int, Int> {
        val counts = HashMap<Int, Int>()
        for (item in input) {
            counts.increment(item)
        }
        val sorted = counts.entries.sortedBy { it.value }
        val product = { acc: Int, entry: MutableMap.MutableEntry<Int, Int> -> acc * entry.key }
        return sorted.takeLast(3).fold(1, product) to
                sorted.take(3).fold(1, product)
    }
}
