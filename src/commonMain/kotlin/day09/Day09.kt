package day09

import kodvent.grid.Grid
import kodvent.grid.Position
import kodvent.grid.toMutableGrid

class Day09 {
    private fun Char.hasRightConnector(): Boolean {
        return when (this) {
            '-', 'F', 'L' -> true
            else -> false
        }
    }

    private fun Char.hasLeftConnector(): Boolean {
        return when (this) {
            '-', '7', 'J' -> true
            else -> false
        }
    }

    private fun Char.hasTopConnector(): Boolean {
        return when (this) {
            '|', 'L', 'J' -> true
            else -> false
        }
    }

    private fun Char.hasBottomConnector(): Boolean {
        return when (this) {
            '|', 'F', '7' -> true
            else -> false
        }
    }

    private fun Char.isObstruction(): Boolean {
        return this == OBSTRUCTION
    }

    fun part1(inputGrid: Grid<Char>): Long {
        val grid = inputGrid.toMutableGrid()
        do {
            var modified = false
            for (x in 0..<grid.width) {
                for (y in 0..<grid.height) {
                    if (grid[x, y] == '.') {
                        val left = grid.getOrDefault(Position(x - 1, y), OBSTRUCTION)
                        val right = grid.getOrDefault(Position(x + 1, y), OBSTRUCTION)
                        val top = grid.getOrDefault(Position(x, y - 1), OBSTRUCTION)
                        val bottom = grid.getOrDefault(Position(x, y + 1), OBSTRUCTION)

                        if (left.hasRightConnector() && right.hasLeftConnector() ||
                            top != '.' && !top.hasBottomConnector() &&
                            bottom != '.' && !bottom.hasTopConnector()
                        ) {
                            grid[x, y] = '-'
                            modified = true
                        }

                        if (top.hasBottomConnector() && bottom.hasTopConnector() ||
                            left != '.' && !left.hasRightConnector() &&
                            right != '.' && !right.hasLeftConnector()
                        ) {
                            grid[x, y] = '|'
                            modified = true
                        }

                        if (left.hasRightConnector() && top.hasBottomConnector() ||
                            right != '.' && !right.hasLeftConnector() &&
                            bottom != '.' && !bottom.hasTopConnector()
                        ) {
                            grid[x, y] = 'J'
                            modified = true
                        }

                        if (left.hasRightConnector() && bottom.hasTopConnector() ||
                            right != '.' && !right.hasLeftConnector() &&
                            top != '.' && !top.hasBottomConnector()
                        ) {
                            grid[x, y] = '7'
                            modified = true
                        }

                        if (right.hasLeftConnector() && top.hasBottomConnector() ||
                            left != '.' && !left.hasRightConnector() &&
                            bottom != '.' && !bottom.hasTopConnector()
                        ) {
                            grid[x, y] = 'L'
                            modified = true
                        }

                        if (right.hasLeftConnector() && bottom.hasTopConnector() ||
                            left != '.' && !left.hasRightConnector() &&
                            top != '.' && !top.hasBottomConnector()
                        ) {
                            grid[x, y] = 'F'
                            modified = true
                        }
                    }
                }
            }
        } while (modified)

        println(grid)
        return grid.width.toLong()
    }

    fun part2(grid: Grid<Char>): Long {
        return grid.height.toLong()
    }

    companion object {
        const val OBSTRUCTION = '#'
    }
}
