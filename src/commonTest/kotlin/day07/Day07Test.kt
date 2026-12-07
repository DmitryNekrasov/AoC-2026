package day07

import kodvent.grid.Position
import readLines
import kotlin.test.Test
import kotlin.test.assertEquals

class Day07Test {

    companion object {
        const val DAY = "07"
        val solution = Day07()
    }

    private fun readInput(fileName: String): List<String> {
        return readLines("src/commonTest/kotlin/day$DAY/$fileName")
    }

    @Test
    fun testPart1WithTestData() {
        val input = readInput("Day${DAY}_test01.txt")
        val result = solution.solve(input, "SHOVEL")
        assertEquals(Position(10185, 13797), result)
    }

    @Test
    fun testPart1WithFullData() {
        val input = readInput("Day${DAY}.txt")
        val result = solution.solve(input, "SHOVEL")
        println("Part 1 result = $result")
        assertEquals(Position(16928,11365), result)
    }

    @Test
    fun testPart2WithFullData() {
        val input = readInput("Day${DAY}.txt")
        val result = solution.solve(input, "X")
        println("Part 2 result = $result")
    }
}
