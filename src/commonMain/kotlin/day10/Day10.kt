package day10

import kodvent.datastructures.Heap
import kodvent.graph.bfs
import kodvent.grid.Direction
import kodvent.grid.Grid
import kodvent.grid.Position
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
        val start = grid.positionsOf('@')
        val toDestination = bfs(starts = grid.positionsOf('S')) { from ->
            grid.neighbors(from).filter { grid[it] != '#' }
        }

        fun estimate(robots: List<Position>) = robots.maxOf { toDestination.getValue(it) }

        val steps = hashMapOf(start to 0)
        val queue = Heap<Pair<Int, List<Position>>>(compareBy { it.first })
        queue.push(estimate(start) to start)
        while (true) {
            val (_, robots) = queue.pop()
            val taken = steps.getValue(robots)
            if (estimate(robots) == 0) return taken.toLong()
            for (direction in Direction.entries) {
                val moved = robots.map { robot -> (robot + direction).takeIf { grid[it] != '#' } ?: robot }
                if (taken + 1 < (steps[moved] ?: Int.MAX_VALUE)) {
                    steps[moved] = taken + 1
                    queue.push(taken + 1 + estimate(moved) to moved)
                }
            }
        }
    }

    fun part2(grids: List<Grid<Char>>): Long {
        return grids.fold(1L) { acc, grid -> acc * solveBroadcast(grid) }
    }
}
