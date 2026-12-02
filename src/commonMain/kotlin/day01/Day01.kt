package day01

import kodvent.collections.counts
import kodvent.collections.kLargestBy
import kodvent.collections.kSmallestBy

class Day01 {
    fun solve(input: List<Int>): List<Int> {
        val counts = input.counts().entries
        return listOf(counts.kLargestBy(3) { it.value }, counts.kSmallestBy(3) { it.value })
            .map { it.fold(1) { acc, entry -> acc * entry.key } }
    }
}
