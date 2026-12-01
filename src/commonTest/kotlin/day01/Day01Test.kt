package day01

import readLines
import kotlin.test.Test
import kotlin.test.assertEquals

class Day01Test {

    companion object {
        const val DAY = "01"
        val solution = Day01()
    }

    private fun readInput(fileName: String): List<Int> {
        return readLines("src/commonTest/kotlin/day$DAY/$fileName").map(String::toInt)
    }

    @Test
    fun testPart1WithTestData() {
        val input = readInput("Day${DAY}_test01.txt")
        val (ans1, _) = solution.solve(input)
        assertEquals(186276, ans1)
    }

    @Test
    fun testPart1WithFullData() {
        val input = readInput("Day${DAY}.txt")
        val (ans1, _) = solution.solve(input)
        println("Part 1 result = $ans1")
    }

    @Test
    fun testPart2WithTestData() {
        val input = readInput("Day${DAY}_test01.txt")
        val (_, ans2) = solution.solve(input)
        assertEquals(193050, ans2)
    }

    @Test
    fun testPart2WithFullData() {
        val input = readInput("Day${DAY}.txt")
        val (_, ans2) = solution.solve(input)
        println("Part 2 result = $ans2")
    }
}
