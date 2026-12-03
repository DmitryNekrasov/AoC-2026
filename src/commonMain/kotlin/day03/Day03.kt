package day03

import kodvent.grid.Grid
import kodvent.grid.Position

class Day03 {
    fun part1(grid: Grid<Char>): Int {
        var ans = 0
        for (x in 0..<grid.width) {
            for (y in 0..<grid.height) {
                if (grid[x, y] == '#') {
                    for (i in 1..<minOf(grid.width - x, grid.height - y)) {
                        if (grid[x + i, y] == '#' && grid[x, y + i] == '#' && grid[x + i, y + i] == '#') {
                            ans++
                        }
                    }
                }
            }
        }
        return ans
    }

    fun part2(grid: Grid<Char>): Int {
        var ans = 0
        for (x1 in 0..<grid.width) {
            for (y1 in 0..<grid.height) {
                if (grid[x1, y1] == '#') {
                    for (x2 in x1 + 1..<grid.width) {
                        for (y2 in y1 + 1..<grid.height) {
                            if (x1 == x2 && y1 == y2) continue
                            if (grid[x2, y2] == '#') {
                                val dx = x2 - x1
                                val dy = y2 - y1
                                val p3 = Position(x2 - dy, y2 + dx)
                                val p4 = Position(x1 - dy, y1 + dx)
                                if (p3 in grid && grid[p3] == '#' && p4 in grid && grid[p4] == '#') {
                                    ans++
                                }
                            }
                        }
                    }
                }
            }
        }
        return ans + part1(grid)
    }
}
