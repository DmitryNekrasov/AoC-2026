package day09

import kodvent.grid.Grid

class Day09 {
    fun part1(grid: Grid<Char>): Long {
        println(grid)
        return grid.width.toLong()
    }

    fun part2(grid: Grid<Char>): Long {
        return grid.height.toLong()
    }
}
