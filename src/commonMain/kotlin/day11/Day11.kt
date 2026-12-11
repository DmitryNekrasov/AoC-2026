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

    fun part2(input: List<String>): Long {
        return input.size * 10L
    }
}
