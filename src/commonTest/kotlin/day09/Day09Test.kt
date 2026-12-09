package day09

import kodvent.grid.Grid
import kodvent.grid.toGrid
import readLines
import kotlin.test.Test
import kotlin.test.assertEquals

class Day09Test {

    companion object {
        const val DAY = "09"
        val solution = Day09()
    }

    private fun readInput(fileName: String): Grid<Char> {
        return readLines("src/commonTest/kotlin/day$DAY/$fileName").toGrid()
    }

    @Test
    fun testPart1WithTestData() {
        val grid = readInput("Day${DAY}_test01.txt")
        val result = solution.part1(grid)
        assertEquals(1853455L, result)
    }

    @Test
    fun testPart1WithFullData() {
        val grid = readInput("Day${DAY}.txt")
        val result = solution.part1(grid)
        assertEquals(7983854902L, result)
        println("Part 1 result = $result")
    }

    @Test
    fun testPart2WithTestData() {
        val grid = readInput("Day${DAY}_test01.txt")
        val result = solution.part2(grid)
        assertEquals(2663193L, result)
    }

    @Test
    fun testPart2WithFullData() {
        val grid = readInput("Day${DAY}.txt")
        val result = solution.part2(grid)
        println("Part 2 result = $result")
        assertEquals(8670422589L, result)
    }
}
