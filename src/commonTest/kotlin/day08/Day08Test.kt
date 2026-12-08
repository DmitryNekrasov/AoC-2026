package day08

import kodvent.input.ints
import readLines
import kotlin.test.Test
import kotlin.test.assertEquals

class Day08Test {

    companion object {
        const val DAY = "08"
        val solution = Day08()
    }

    private data class Input(val seed: String, val start: Int, val length: Int)

    private fun readInput(fileName: String): Input {
        val lines = readLines("src/commonTest/kotlin/day$DAY/$fileName")
        val seed = lines[0].split(" ").last()
        val start = lines[1].ints().single()
        val length = lines[2].ints().single()
        return Input(seed, start, length)
    }

    @Test
    fun testPart1WithTestData() {
        val (lines, seed, length) = readInput("Day${DAY}_test01.txt")
        val result = solution.part1(lines, seed, length)
        assertEquals("dceacbed", result)
    }

    @Test
    fun testPart1WithFullData() {
        val (lines, seed, length) = readInput("Day${DAY}.txt")
        val result = solution.part1(lines, seed, length)
        println("Part 1 result = $result")
    }

    @Test
    fun testPart2WithTestData() {
        val (lines, seed, length) = readInput("Day${DAY}_test01.txt")
        val result = solution.part2(lines, seed, length)
        assertEquals("edebcaac", result)
    }

    @Test
    fun testPart2WithFullData() {
        val (lines, seed, length) = readInput("Day${DAY}.txt")
        val result = solution.part2(lines, seed, length)
        println("Part 2 result = $result")
    }
}
