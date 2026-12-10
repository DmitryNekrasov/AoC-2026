package day10

import kodvent.grid.Grid

class Day10 {
    fun part1(grids: List<Grid<Char>>): Long {
        println(grids)
        return grids.size.toLong()
    }

    fun part2(grids: List<Grid<Char>>): Long {
        return grids.size * 10L
    }
}
