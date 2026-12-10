package day10

import kodvent.graph.bfs
import kodvent.grid.Direction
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

    private fun solveBroadcast(grid: Grid<Char>): Long {
        val shelters = grid.positionsOf('S').toSet()
        return bfs(start = grid.positionsOf('@')) { robots ->
            Direction.entries.map { direction ->
                robots.map { robot -> (robot + direction).takeIf { grid[it] != '#' } ?: robot }
            }
        }.filter { (robots, _) -> robots.all { it in shelters } }.values.min().toLong()
    }

    fun part2(grids: List<Grid<Char>>): Long {
        return grids.fold(1L) { acc, grid -> acc * solveBroadcast(grid) }
    }
}
