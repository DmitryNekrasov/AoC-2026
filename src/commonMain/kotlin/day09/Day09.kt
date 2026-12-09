package day09

import kodvent.datastructures.DisjointSetUnion
import kodvent.datastructures.Enumerator
import kodvent.grid.Direction
import kodvent.grid.Direction.DOWN
import kodvent.grid.Direction.LEFT
import kodvent.grid.Direction.RIGHT
import kodvent.grid.Direction.UP
import kodvent.grid.Grid
import kodvent.grid.Position
import kodvent.grid.count
import kodvent.grid.mapIndexed
import kodvent.grid.toMutableGrid

class Day09 {
    private val pipes = mapOf(
        '|' to setOf(UP, DOWN), '-' to setOf(LEFT, RIGHT), 'F' to setOf(DOWN, RIGHT),
        '7' to setOf(DOWN, LEFT), 'L' to setOf(UP, RIGHT), 'J' to setOf(UP, LEFT),
    )

    private val costs = mapOf('|' to 2, '-' to 3, 'F' to 5, '7' to 7, 'L' to 11, 'J' to 13)

    private fun Grid<Char>.repaired(singleLoop: Boolean): Grid<Char> {
        val grid = toMutableGrid()
        val ids = Enumerator<Position>()
        val circuits = DisjointSetUnion(count { it != OBSTRUCTION })

        fun join(position: Position) =
            pipes[grid[position]]?.forEach { circuits.union(ids[position], ids[position + it]) }

        fun closesLoopEarly(from: Position, to: Position) =
            singleLoop && circuits.count > 1 && circuits.connected(ids[from], ids[to])

        fun fits(pipe: Char, position: Position) = Direction.entries.all { direction ->
            val next = position + direction
            val connects = direction in pipes.getValue(pipe)
            when (val neighbor = grid.getOrDefault(next, OBSTRUCTION)) {
                DAMAGED_TRACE -> !(connects && closesLoopEarly(position, next))
                else -> connects == (direction.opposite in pipes[neighbor].orEmpty())
            }
        }

        positions.forEach { join(it) }
        do {
            val damaged = grid.positionsOf(DAMAGED_TRACE)
            for (position in damaged) {
                grid[position] = pipes.keys.singleOrNull { fits(it, position) } ?: continue
                join(position)
            }
        } while (grid.count { it == DAMAGED_TRACE } < damaged.size)
        return grid
    }

    private fun Grid<Char>.printTime(): Long =
        mapIndexed { (x, y), pipe -> (costs[pipe] ?: 0) * (1L + y + 1000 * x) }.values.sum()

    fun part1(inputGrid: Grid<Char>): Long = inputGrid.repaired(singleLoop = false).printTime()

    fun part2(inputGrid: Grid<Char>): Long = inputGrid.repaired(singleLoop = true).printTime()

    companion object {
        const val OBSTRUCTION = '#'
        const val DAMAGED_TRACE = '.'
    }
}
