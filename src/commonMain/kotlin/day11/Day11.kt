package day11

import kodvent.input.longs

class Day11 {
    private fun processLine(acc: Long, line: String): Long {
        val numbers = line.longs()
        if ('>' in line && acc <= numbers.last() || '<' in line && acc >= numbers.last()) return acc
        return if (line.startsWith("acc = acc"))
            acc + numbers.first()
        else
            numbers.first() - acc
    }

    fun part1(input: List<String>): Long {
        return input.fold(2026L) { acc, line -> processLine(acc, line) }
    }

    private fun List<LongRange>.clip(bounds: LongRange): List<LongRange> {
        return mapNotNull { (maxOf(it.first, bounds.first)..minOf(it.last, bounds.last)).takeUnless(LongRange::isEmpty) }
    }

    private fun List<LongRange>.merged(): List<LongRange> {
        val result = mutableListOf<LongRange>()
        for (range in sortedBy { it.first }) {
            val previous = result.lastOrNull()
            if (previous != null && previous.last + 1 == range.first)
                result[result.lastIndex] = previous.first..range.last
            else
                result += range
        }
        return result
    }

    private fun undoLine(after: List<LongRange>, line: String): List<LongRange> {
        val numbers = line.longs()
        val x = numbers.first()
        val limit = numbers.last()
        val executed = if (line.startsWith("acc = acc"))
            after.map { it.first - x..it.last - x }
        else
            after.map { x - it.last..x - it.first }
        return when {
            '>' in line -> executed.clip(limit + 1..Long.MAX_VALUE) + after.clip(Long.MIN_VALUE..limit)
            '<' in line -> executed.clip(Long.MIN_VALUE..<limit) + after.clip(limit..Long.MAX_VALUE)
            else -> executed
        }.merged()
    }

    fun part2(input: List<String>): Long {
        return input.foldRight(listOf(2026L..2026L)) { line, ranges -> undoLine(ranges, line) }
            .sumOf { it.last - it.first + 1 }
    }
}
