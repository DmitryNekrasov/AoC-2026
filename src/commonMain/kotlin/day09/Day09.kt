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

    private fun Grid<Char>.fillGridUniquely(): MutableGrid<Char> {
        val grid = toMutableGrid()
        do {
            var modified = false
            for (x in 0..<grid.width) {
                for (y in 0..<grid.height) {
                    if (grid[x, y] == '.') {
                        val left = grid.getOrDefault(Position(x - 1, y), OBSTRUCTION)
                        val right = grid.getOrDefault(Position(x + 1, y), OBSTRUCTION)
                        val top = grid.getOrDefault(Position(x, y - 1), OBSTRUCTION)
                        val bottom = grid.getOrDefault(Position(x, y + 1), OBSTRUCTION)

                        var currentModified = true
                        when {
                            left.hasRightConnector() && right.hasLeftConnector() ||
                                    top != DAMAGED_TRACE && !top.hasBottomConnector() &&
                                    bottom != DAMAGED_TRACE && !bottom.hasTopConnector() -> grid[x, y] = '-'

                            top.hasBottomConnector() && bottom.hasTopConnector() ||
                                    left != DAMAGED_TRACE && !left.hasRightConnector() &&
                                    right != DAMAGED_TRACE && !right.hasLeftConnector() -> grid[x, y] = '|'

                            left.hasRightConnector() && top.hasBottomConnector() ||
                                    right != DAMAGED_TRACE && !right.hasLeftConnector() &&
                                    bottom != DAMAGED_TRACE && !bottom.hasTopConnector() -> grid[x, y] = 'J'

                            left.hasRightConnector() && bottom.hasTopConnector() ||
                                    right != DAMAGED_TRACE && !right.hasLeftConnector() &&
                                    top != DAMAGED_TRACE && !top.hasBottomConnector() -> grid[x, y] = '7'

                            right.hasLeftConnector() && top.hasBottomConnector() ||
                                    left != DAMAGED_TRACE && !left.hasRightConnector() &&
                                    bottom != DAMAGED_TRACE && !bottom.hasTopConnector() -> grid[x, y] = 'L'

                            right.hasLeftConnector() && bottom.hasTopConnector() ||
                                    left != DAMAGED_TRACE && !left.hasRightConnector() &&
                                    top != DAMAGED_TRACE && !top.hasBottomConnector() -> grid[x, y] = 'F'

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

    fun part2(grid: Grid<Char>): Long {
        return grid.height.toLong()
    }

    companion object {
        const val OBSTRUCTION = '#'
        const val DAMAGED_TRACE = '.'
    }
}
