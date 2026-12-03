package day03

import kodvent.grid.Grid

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
                                val x3 = x2 - dy
                                val y3 = y2 + dx
                                val x4 = x1 - dy
                                val y4 = y1 + dx
                                if (x3 >= 0 && y3 < grid.height && grid[x3, y3] == '#' &&
                                    x4 >= 0 && y4 < grid.height && grid[x4, y4] == '#'
                                ) {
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
