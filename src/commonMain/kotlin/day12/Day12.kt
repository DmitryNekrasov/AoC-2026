package day12

import kodvent.datastructures.Heap
import kodvent.graph.bfs
import kodvent.grid.Direction
import kodvent.grid.Direction.*
import kodvent.grid.Grid
import kodvent.grid.Position
import kodvent.grid.neighbors

class Day12 {
    private data class Door(val position: Position, val side: Direction)

    private val ways = listOf(LEFT to UP, LEFT to DOWN, LEFT to RIGHT, UP to RIGHT, DOWN to RIGHT, UP to DOWN)

    private fun Grid<*>.middle(side: Direction) = Position(width / 2, height / 2) + side * (width / 2)

    private fun mundane(grid: Grid<Char>): List<Long> = ways.map { (from, to) ->
        val steps = bfs(grid.middle(from)) { cell -> grid.neighbors(cell).filter { grid[it] == '.' } }
        steps[grid.middle(to)]?.toLong() ?: NO_WAY
    }

    private fun dijkstra(graph: Map<Door, List<Pair<Door, Long>>>, start: Door, target: Door): Long {
        val costs = hashMapOf(start to 0L)
        val queue = Heap<Pair<Long, Door>>(compareBy { it.first })
        queue.push(0L to start)
        while (queue.isNotEmpty()) {
            val (cost, door) = queue.pop()
            if (door == target) return cost
            for ((next, step) in graph[door].orEmpty()) {
                if (cost + step < (costs[next] ?: NO_WAY)) {
                    costs[next] = cost + step
                    queue.push(cost + step to next)
                }
            }
        }
        return NO_WAY
    }

    private fun recursive(grid: Grid<Char>, inner: (Char) -> List<Long>): List<Long> {
        val graph = hashMapOf<Door, MutableList<Pair<Door, Long>>>()

        fun connect(a: Door, b: Door, cost: Long) {
            graph.getOrPut(a) { mutableListOf() } += b to cost
            graph.getOrPut(b) { mutableListOf() } += a to cost
        }

        for (position in grid.positions) {
            val costs = inner(grid[position])
            ways.forEachIndexed { way, (a, b) ->
                if (costs[way] != NO_WAY) connect(Door(position, a), Door(position, b), costs[way])
            }
            for (side in listOf(RIGHT, DOWN)) {
                if (position + side in grid) connect(Door(position, side), Door(position + side, side.opposite), 1)
            }
        }
        return ways.map { (from, to) -> dijkstra(graph, Door(grid.middle(from), from), Door(grid.middle(to), to)) }
    }

    fun part1(rooms: Map<Char, Room>): Long {
        val cache = hashMapOf<Pair<Char, Int>, List<Long>>()

        fun ans(room: Char, level: Int): List<Long> = cache.getOrPut(room to level) {
            if (level == MUNDANE_LEVEL)
                mundane(rooms.getValue(room).mundane)
            else
                recursive(rooms.getValue(room).recursive) { ans(it, level + 1) }
        }

        return ans('T', 0)[ways.indexOf(LEFT to RIGHT)]
    }

    fun part2(rooms: Map<Char, Room>): Long {
        return rooms.size * 10L
    }

    companion object {
        const val MUNDANE_LEVEL = 9
        const val NO_WAY = Long.MAX_VALUE
    }
}
