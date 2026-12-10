package day10

import kodvent.grid.Grid
import kodvent.grid.toGrid
import kodvent.input.sections
import readLines
import kotlin.test.Test
import kotlin.test.assertEquals

class Day10Test {

    companion object {
        const val DAY = "10"
        val solution = Day10()
    }

    private fun readInput(fileName: String): List<Grid<Char>> {
        val grids = readLines("src/commonTest/kotlin/day$DAY/$fileName").sections().map { it.toGrid() }
        return grids
    }

    @Test
    fun testPart1WithTestData() {
        val grids = readInput("Day${DAY}_test01.txt")
        val result = solution.part1(grids)
        assertEquals(48384L, result)
    }

    @Test
    fun testPart1WithFullData() {
        val grids = readInput("Day${DAY}.txt")
        val result = solution.part1(grids)
        println("Part 1 result = $result")
    }

    @Test
    fun testPart2WithTestData() {
        val grids = readInput("Day${DAY}_test01.txt")
        val result = solution.part2(grids)
        assertEquals(11424L, result)
    }

    @Test
    fun testPart2WithFullData() {
        val grids = readInput("Day${DAY}.txt")
        val result = solution.part2(grids)
        println("Part 2 result = $result")
    }
}
