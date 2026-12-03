package day03

import kodvent.grid.Grid

class Day03 {
    fun part1(grid: Grid<Char>): Int {
        return grid.width
    }

    fun part2(grid: Grid<Char>): Int {
        return grid.width * grid.height
    }
}
