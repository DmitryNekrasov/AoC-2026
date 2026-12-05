package day05

import readLines
import kotlin.test.Test
import kotlin.test.assertEquals

class Day05Test {

    companion object {
        const val DAY = "05"
        val solution = Day05()
    }

    private fun readInput(fileName: String): List<String> {
        return readLines("src/commonTest/kotlin/day$DAY/$fileName")
    }

    @Test
    fun testPart1WithTestData() {
        val buttons = listOf(
            Number(9),
            Multiply(9),
            Divide(2),
            Replace(1, 9),
            Oct,
            Backspace
        )
        val result = solution.part1(buttons)
        assertEquals(4268, result)
    }

    @Test
    fun testPart1WithFullData() {
        val buttons = listOf(
            Multiply(5),
            Number(6),
            Replace(0, 9),
            Divide(3),
            Replace(1, 9),
            Backspace,
            Oct,
            Multiply(6),
            Number(7)
        )
        val result = solution.part1(buttons)
        println("Part 1 result = $result")
    }

    @Test
    fun testPart2WithTestData() {
        val input = readInput("Day${DAY}_test01.txt")
        val result = solution.part2(input)
        assertEquals(0, result)
    }

    @Test
    fun testPart2WithFullData() {
        val input = readInput("Day${DAY}.txt")
        val result = solution.part2(input)
        println("Part 2 result = $result")
    }
}
