package day06

import kodvent.input.ints
import readLines
import kotlin.test.Test
import kotlin.test.assertEquals

class Day06Test {

    companion object {
        const val DAY = "06"
        val solution = Day06()
    }

    private fun readInput(fileName: String): List<List<Int>> {
        return readLines("src/commonTest/kotlin/day$DAY/$fileName").map(String::ints)
    }

    @Test
    fun testPart1WithTestData() {
        val input = readInput("Day${DAY}_test01.txt")
        val result = solution.part1(input)
        assertEquals(6, result)
    }

    @Test
    fun testPart1WithFullData() {
        val input = readInput("Day${DAY}.txt")
        val result = solution.part1(input)
        println("Part 1 result = $result")
        assertEquals(987, result)
    }

    @Test
    fun testPart2WithTestData() {
        val input = readInput("Day${DAY}_test01.txt")
        val result = solution.part2(input)
        println("Part 2 test data result = $result")
    }

    @Test
    fun testPart2WithFullData() {
        val input = readInput("Day${DAY}.txt")
        val result = solution.part2(input)
        println("Part 2 result = $result")
        println("ans is = ${result[4]}")
    }
}
