package day01

import kodvent.collections.counts
import kodvent.collections.kLargestBy
import kodvent.collections.kSmallestBy

class Day01 {
    fun solve(input: List<Int>): List<Int> {
        val counts = input.counts()
        return listOf(
            counts.keys.kLargestBy(3, counts::getValue),
            counts.keys.kSmallestBy(3, counts::getValue)
        ).map { it.fold(1, Int::times) }
    }
}
