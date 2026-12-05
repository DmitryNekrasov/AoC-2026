package day05

import readLines
import kotlin.test.Test
import kotlin.test.assertEquals

class Day05Test {

    companion object {
        const val DAY = "05"
        val solution = Day05()
    }

    private val testData = listOf(
        Number(9),
        Multiply(9),
        Divide(2),
        Replace(1, 9),
        Oct,
        Backspace
    )

    private val fullDada = listOf(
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

    @Test
    fun testPart1WithTestData() {
        val result = solution.part1(testData)
        assertEquals(4268, result)
    }

    @Test
    fun testPart1WithFullData() {
        val result = solution.part1(fullDada)
        println("Part 1 result = $result")
    }

    @Test
    fun testPart2WithTestData() {
        val result = solution.part2(testData)
        assertEquals(35332647, result)
    }

    @Test
    fun testPart2WithFullData() {
        val result = solution.part2(fullDada)
        println("Part 2 result = $result")
    }
}
