package day09

import kodvent.grid.Grid
import kodvent.grid.MutableGrid
import kodvent.grid.Position
import kodvent.grid.toMutableGrid

class Day09 {
    private fun Char.hasRightConnector(): Boolean = when (this) {
        '-', 'F', 'L' -> true
        else -> false
    }

    private fun Char.hasLeftConnector(): Boolean = when (this) {
        '-', '7', 'J' -> true
        else -> false
    }


    private fun Char.hasTopConnector(): Boolean = when (this) {
        '|', 'L', 'J' -> true
        else -> false
    }


    private fun Char.hasBottomConnector(): Boolean = when (this) {
        '|', 'F', '7' -> true
        else -> false
    }

    private val Char.cost: Long
        get() = when (this) {
            '|' -> 2L
            '-' -> 3L
            'F' -> 5L
            '7' -> 7L
            'L' -> 11L
            'J' -> 13L
            else -> 0L
        }

    private fun Grid<Char>.calculateTime(): Long {
        var result = 0L
        for (x in 0..<width) {
            for (y in 0..<height) {
                result += get(x, y).cost * (1 + y + 1000 * x)
            }
        }
        return result
    }

    private fun Grid<Char>.fourNeighbours(position: Position): List<Char> = listOf(
        getOrDefault(position + Position(-1, 0), OBSTRUCTION),
        getOrDefault(position + Position(1, 0), OBSTRUCTION),
        getOrDefault(position + Position(0, -1), OBSTRUCTION),
        getOrDefault(position + Position(0, 1), OBSTRUCTION)
    )

    private fun Grid<Char>.uniquelyDefinesHorizontalPipe(position: Position): Boolean {
        val (left, right, top, bottom) = fourNeighbours(position)
        return left.hasRightConnector() && right.hasLeftConnector() ||
                top != DAMAGED_TRACE && !top.hasBottomConnector() &&
                bottom != DAMAGED_TRACE && !bottom.hasTopConnector()
    }

    private fun Grid<Char>.uniquelyDefinesVerticalPipe(position: Position): Boolean {
        val (left, right, top, bottom) = fourNeighbours(position)
        return top.hasBottomConnector() && bottom.hasTopConnector() ||
                left != DAMAGED_TRACE && !left.hasRightConnector() &&
                right != DAMAGED_TRACE && !right.hasLeftConnector()
    }

    private fun Grid<Char>.uniquelyDefinesRightBottomPipe(position: Position): Boolean {
        val (left, right, top, bottom) = fourNeighbours(position)
        return left.hasRightConnector() && top.hasBottomConnector() ||
                right != DAMAGED_TRACE && !right.hasLeftConnector() &&
                bottom != DAMAGED_TRACE && !bottom.hasTopConnector()
    }

    private fun Grid<Char>.uniquelyDefinesRightTopPipe(position: Position): Boolean {
        val (left, right, top, bottom) = fourNeighbours(position)
        return left.hasRightConnector() && bottom.hasTopConnector() ||
                right != DAMAGED_TRACE && !right.hasLeftConnector() &&
                top != DAMAGED_TRACE && !top.hasBottomConnector()
    }

    private fun Grid<Char>.uniquelyDefinesLeftBottomPipe(position: Position): Boolean {
        val (left, right, top, bottom) = fourNeighbours(position)
        return right.hasLeftConnector() && top.hasBottomConnector() ||
                left != DAMAGED_TRACE && !left.hasRightConnector() &&
                bottom != DAMAGED_TRACE && !bottom.hasTopConnector()
    }

    private fun Grid<Char>.uniquelyDefinesLeftTopPipe(position: Position): Boolean {
        val (left, right, top, bottom) = fourNeighbours(position)
        return right.hasLeftConnector() && bottom.hasTopConnector() ||
                left != DAMAGED_TRACE && !left.hasRightConnector() &&
                top != DAMAGED_TRACE && !top.hasBottomConnector()
    }

    private fun Grid<Char>.fillGridUniquely(): MutableGrid<Char> {
        val grid = toMutableGrid()
        do {
            var modified = false
            for (x in 0..<grid.width) {
                for (y in 0..<grid.height) {
                    val position = Position(x, y)
                    if (grid[position] == '.') {
                        var currentModified = true
                        when {
                            grid.uniquelyDefinesHorizontalPipe(position) -> grid[x, y] = '-'
                            grid.uniquelyDefinesVerticalPipe(position) -> grid[x, y] = '|'
                            grid.uniquelyDefinesRightBottomPipe(position) -> grid[x, y] = 'J'
                            grid.uniquelyDefinesRightTopPipe(position) -> grid[x, y] = '7'
                            grid.uniquelyDefinesLeftBottomPipe(position) -> grid[x, y] = 'L'
                            grid.uniquelyDefinesLeftTopPipe(position) -> grid[x, y] = 'F'
                            else -> currentModified = false
                        }
                        modified = modified || currentModified
                    }
                }
            }
        } while (modified)
        return grid
    }

    fun part1(inputGrid: Grid<Char>): Long {
        val grid = inputGrid.fillGridUniquely()
        return grid.calculateTime()
    }

    fun part2(inputGrid: Grid<Char>): Long {
        val grid = inputGrid.fillGridUniquely()

        fun dfs(from: Position) {
            if (from !in grid || grid[from] != DAMAGED_TRACE) return

        }

        for (x in 0..<grid.width) {
            for (y in 0..<grid.height) {
                val position = Position(x, y)
                if (grid[position] == '.') {
                    dfs(position)
                }
            }
        }

        return grid.calculateTime()
    }

    companion object {
        const val OBSTRUCTION = '#'
        const val DAMAGED_TRACE = '.'
    }
}
