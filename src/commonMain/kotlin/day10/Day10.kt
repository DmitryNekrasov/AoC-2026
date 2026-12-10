package day10

import kodvent.graph.bfs
import kodvent.grid.Grid
import kodvent.grid.neighbors

class Day10 {
    private fun solve(grid: Grid<Char>): Long {
        val destinations = grid.positionsOf('S').toSet()
        return bfs(starts = grid.positionsOf('@')) { from ->
            grid.neighbors(from).filter { grid[it] == '.' || grid[it] == 'S' }
        }.filter { it.key in destinations }.values.sum().toLong()
    }

    fun part1(grids: List<Grid<Char>>): Long {
        return grids.fold(1L) { acc, grid -> acc * solve(grid) }
    }

    fun part2(grids: List<Grid<Char>>): Long {
        return grids.size * 10L
    }
}
