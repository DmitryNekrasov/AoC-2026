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
        return grid.width * grid.height
    }
}
