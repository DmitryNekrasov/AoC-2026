package day05

import kotlin.test.Test
import kotlin.test.assertEquals

class Day05Test {

    companion object {
        const val DAY = "05"
        val solution = Day05()
    }

    private val testData = listOf("[9]", "[*9]", "[/2]", "[1->9]", "[oct]", "[bksp]")

    private val fullDada = listOf("[*5]", "[6]", "[0->9]", "[/3]", "[1->9]", "[bksp]", "[oct]", "[*6]", "[7]")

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
