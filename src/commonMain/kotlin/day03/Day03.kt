package day03

import kodvent.grid.Grid
import kodvent.grid.Position

class Day03 {
    fun part1(grid: Grid<Char>): Int = grid.squareSides().count { it.y == 0 }

    fun part2(grid: Grid<Char>): Int = grid.squareSides().size

    private fun Grid<Char>.squareSides(): List<Position> {
        val trees = positionsOf('#')
        return trees.flatMap { a ->
            trees.map { it - a }.filter { side ->
                val next = side.turnRight()
                side.x > 0 && side.y >= 0 && getOrNull(a + next) == '#' && getOrNull(a + side + next) == '#'
            }
        }
    }

    private fun Position.turnRight() = Position(-y, x)
}