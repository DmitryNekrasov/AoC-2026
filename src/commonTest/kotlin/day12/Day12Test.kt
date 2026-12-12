package day12

import kodvent.grid.toGrid
import kodvent.input.sections
import readLines
import kotlin.test.Test
import kotlin.test.assertEquals

class Day12Test {

    companion object {
        const val DAY = "12"
        val solution = Day12()
    }

    private fun readInput(fileName: String): List<Room> {
        val blocks = readLines("src/commonTest/kotlin/day$DAY/$fileName").sections()
        val rooms = mutableListOf<Room>()
        for (i in 0..<blocks.lastIndex step 3) {
            rooms += Room(
                name = blocks[i][0][blocks[i][0].lastIndex - 2],
                recursive = blocks[i + 1].toGrid(),
                mundane = blocks[i + 2].toGrid()
            )
        }
        return rooms
    }

    @Test
    fun testPart1WithTestData() {
        val rooms = readInput("Day${DAY}_test01.txt")
        val result = solution.part1(rooms)
        assertEquals(19472200L, result)
    }

    @Test
    fun testPart1WithFullData() {
        val rooms = readInput("Day${DAY}.txt")
        val result = solution.part1(rooms)
        println("Part 1 result = $result")
    }

    @Test
    fun testPart2WithTestData() {
        val rooms = readInput("Day${DAY}_test01.txt")
        val result = solution.part2(rooms)
        assertEquals(0, result)
    }

    @Test
    fun testPart2WithFullData() {
        val rooms = readInput("Day${DAY}.txt")
        val result = solution.part2(rooms)
        println("Part 2 result = $result")
    }
}
