package day12

import kodvent.graph.bfs
import kodvent.graph.dijkstraLong
import kodvent.grid.Direction
import kodvent.grid.Direction.*
import kodvent.grid.Grid
import kodvent.grid.Position
import kodvent.grid.neighbors

private typealias Ways = Map<Direction, Map<Direction, Long>>

class Day12 {
    private data class Door(val position: Position, val side: Direction)

    private fun Grid<*>.middle(side: Direction) = Position(width / 2, height / 2) + side * (width / 2)

    private fun mundane(grid: Grid<Char>): Ways = Direction.entries.associateWith { from ->
        val steps = bfs(grid.middle(from)) { cell -> grid.neighbors(cell).filter { grid[it] == '.' } }
        Direction.entries.mapNotNull { side -> steps[grid.middle(side)]?.let { side to it.toLong() } }.toMap()
    }

    private fun recursive(grid: Grid<Char>, inner: (Char) -> Ways): Ways = Direction.entries.associateWith { from ->
        val costs = dijkstraLong(Door(grid.middle(from), from)) { (position, side) ->
            val inside = inner(grid[position]).getValue(side).map { (other, cost) -> Door(position, other) to cost }
            if (position + side in grid) inside + (Door(position + side, side.opposite) to 1L) else inside
        }
        Direction.entries.mapNotNull { side -> costs[Door(grid.middle(side), side)]?.let { side to it } }.toMap()
    }

    fun part1(rooms: Map<Char, Room>): Long {
        val cache = hashMapOf<Pair<Char, Int>, Ways>()

        fun ans(room: Char, level: Int): Ways = cache.getOrPut(room to level) {
            if (level == MUNDANE_LEVEL)
                mundane(rooms.getValue(room).mundane)
            else
                recursive(rooms.getValue(room).recursive) { ans(it, level + 1) }
        }

        return ans('T', 0).getValue(LEFT).getValue(RIGHT)
    }

    companion object {
        const val MUNDANE_LEVEL = 9
    }
}
