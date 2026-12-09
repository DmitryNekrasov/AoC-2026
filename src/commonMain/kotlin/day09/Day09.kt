package day09

import kodvent.grid.Grid
import kodvent.grid.MutableGrid
import kodvent.grid.Position
import kodvent.grid.count
import kodvent.grid.neighbors
import kodvent.grid.toMutableGrid

class Day09 {
    private fun Char.hasRightConnector(): Boolean = when (this) {
        '-', 'F', 'L' -> true
        else -> false
    }

    private fun Char.hasLeftConnector(): Boolean = when (this) {
        '-', '7', 'J' -> true
        else -> false
    }


    private fun Char.hasTopConnector(): Boolean = when (this) {
        '|', 'L', 'J' -> true
        else -> false
    }


    private fun Char.hasBottomConnector(): Boolean = when (this) {
        '|', 'F', '7' -> true
        else -> false
    }

    private val Char.cost: Long
        get() = when (this) {
            '|' -> 2L
            '-' -> 3L
            'F' -> 5L
            '7' -> 7L
            'L' -> 11L
            'J' -> 13L
            else -> 0L
        }

    private fun Grid<Char>.calculateTime(): Long {
        var result = 0L
        for (x in 0..<width) {
            for (y in 0..<height) {
                result += get(x, y).cost * (1 + y + 1000 * x)
            }
        }
        return result
    }

    private fun Grid<Char>.fourNeighbours(position: Position): List<Char> = listOf(
        getOrDefault(position + Position(-1, 0), OBSTRUCTION),
        getOrDefault(position + Position(1, 0), OBSTRUCTION),
        getOrDefault(position + Position(0, -1), OBSTRUCTION),
        getOrDefault(position + Position(0, 1), OBSTRUCTION)
    )

    private fun Char.connectors(): List<Position> = buildList {
        if (hasLeftConnector()) add(Position(-1, 0))
        if (hasRightConnector()) add(Position(1, 0))
        if (hasTopConnector()) add(Position(0, -1))
        if (hasBottomConnector()) add(Position(0, 1))
    }

    private fun Grid<Char>.nextAlongPipe(first: Position, second: Position): Position? {
        val ends = get(second).connectors().map { second + it }
        return if (first in ends) ends.first { it != first }.takeIf { it in this } else null
    }

    private fun Grid<Char>.otherEndOfChain(position: Position, traceCount: Int): Position? {
        for (neighbor in neighbors(position)) {
            var first = position
            var second = neighbor
            var length = 2
            while (true) {
                val third = nextAlongPipe(first, second) ?: break
                first = second
                second = third
                length++
            }
            if (first != position && second != position && get(second) == DAMAGED_TRACE && length < traceCount) {
                return second
            }
        }
        return null
    }

    private fun Grid<Char>.uniquelyDefinesHorizontalPipe(position: Position): Boolean {
        val (left, right, top, bottom) = fourNeighbours(position)
        return left.hasRightConnector() && right.hasLeftConnector() ||
                top != DAMAGED_TRACE && !top.hasBottomConnector() &&
                bottom != DAMAGED_TRACE && !bottom.hasTopConnector()
    }

    private fun Grid<Char>.uniquelyDefinesVerticalPipe(position: Position): Boolean {
        val (left, right, top, bottom) = fourNeighbours(position)
        return top.hasBottomConnector() && bottom.hasTopConnector() ||
                left != DAMAGED_TRACE && !left.hasRightConnector() &&
                right != DAMAGED_TRACE && !right.hasLeftConnector()
    }

    private fun Grid<Char>.uniquelyDefinesRightBottomPipe(position: Position): Boolean {
        val (left, right, top, bottom) = fourNeighbours(position)
        return left.hasRightConnector() && top.hasBottomConnector() ||
                right != DAMAGED_TRACE && !right.hasLeftConnector() &&
                bottom != DAMAGED_TRACE && !bottom.hasTopConnector()
    }

    private fun Grid<Char>.uniquelyDefinesRightTopPipe(position: Position): Boolean {
        val (left, right, top, bottom) = fourNeighbours(position)
        return left.hasRightConnector() && bottom.hasTopConnector() ||
                right != DAMAGED_TRACE && !right.hasLeftConnector() &&
                top != DAMAGED_TRACE && !top.hasBottomConnector()
    }

    private fun Grid<Char>.uniquelyDefinesLeftBottomPipe(position: Position): Boolean {
        val (left, right, top, bottom) = fourNeighbours(position)
        return right.hasLeftConnector() && top.hasBottomConnector() ||
                left != DAMAGED_TRACE && !left.hasRightConnector() &&
                bottom != DAMAGED_TRACE && !bottom.hasTopConnector()
    }

    private fun Grid<Char>.uniquelyDefinesLeftTopPipe(position: Position): Boolean {
        val (left, right, top, bottom) = fourNeighbours(position)
        return right.hasLeftConnector() && bottom.hasTopConnector() ||
                left != DAMAGED_TRACE && !left.hasRightConnector() &&
                top != DAMAGED_TRACE && !top.hasBottomConnector()
    }

    private fun Grid<Char>.partiallyDefinesHorizontalPipe(position: Position): Boolean {
        val (left, right, top, bottom) = fourNeighbours(position)
        return (left.hasRightConnector() || left == DAMAGED_TRACE) &&
                (right.hasLeftConnector() || right == DAMAGED_TRACE) &&
                !top.hasBottomConnector() && !bottom.hasTopConnector() &&
                (left.hasRightConnector() || right.hasLeftConnector())
    }

    private fun Grid<Char>.partiallyDefinesVerticalPipe(position: Position): Boolean {
        val (left, right, top, bottom) = fourNeighbours(position)
        return (top.hasBottomConnector() || top == DAMAGED_TRACE) &&
                (bottom.hasTopConnector() || bottom == DAMAGED_TRACE) &&
                !left.hasRightConnector() && !right.hasLeftConnector() &&
                (top.hasBottomConnector() || bottom.hasTopConnector())
    }

    private fun Grid<Char>.partiallyDefinesRightBottomPipe(position: Position): Boolean {
        val (left, right, top, bottom) = fourNeighbours(position)
        return (left.hasRightConnector() || left == DAMAGED_TRACE) &&
                (top.hasBottomConnector() || top == DAMAGED_TRACE) &&
                !right.hasLeftConnector() && !bottom.hasTopConnector() &&
                (left.hasRightConnector() || top.hasBottomConnector())
    }

    private fun Grid<Char>.partiallyDefinesRightTopPipe(position: Position): Boolean {
        val (left, right, top, bottom) = fourNeighbours(position)
        return (left.hasRightConnector() || left == DAMAGED_TRACE) &&
                (bottom.hasTopConnector() || bottom == DAMAGED_TRACE) &&
                !right.hasLeftConnector() && !top.hasBottomConnector() &&
                (left.hasRightConnector() || bottom.hasTopConnector())
    }

    private fun Grid<Char>.partiallyDefinesLeftBottomPipe(position: Position): Boolean {
        val (left, right, top, bottom) = fourNeighbours(position)
        return (right.hasLeftConnector() || right == DAMAGED_TRACE) &&
                (top.hasBottomConnector() || top == DAMAGED_TRACE) &&
                !left.hasRightConnector() && !bottom.hasTopConnector() &&
                (right.hasLeftConnector() || top.hasBottomConnector())
    }

    private fun Grid<Char>.partiallyDefinesLeftTopPipe(position: Position): Boolean {
        val (left, right, top, bottom) = fourNeighbours(position)
        return (right.hasLeftConnector() || right == DAMAGED_TRACE) &&
                (bottom.hasTopConnector() || bottom == DAMAGED_TRACE) &&
                !left.hasRightConnector() && !top.hasBottomConnector() &&
                (right.hasLeftConnector() || bottom.hasTopConnector())
    }

    private fun Grid<Char>.fillGridUniquely(singleLoop: Boolean = false): MutableGrid<Char> {
        val grid = toMutableGrid()
        val traceCount = grid.count { it != OBSTRUCTION }
        do {
            var modified = false
            for (x in 0..<grid.width) {
                for (y in 0..<grid.height) {
                    val position = Position(x, y)
                    if (grid[position] == '.') {
                        val otherEnd = if (singleLoop) grid.otherEndOfChain(position, traceCount) else null
                        if (otherEnd != null) grid[otherEnd] = OBSTRUCTION
                        var currentModified = true
                        when {
                            grid.uniquelyDefinesHorizontalPipe(position) -> grid[x, y] = '-'
                            grid.uniquelyDefinesVerticalPipe(position) -> grid[x, y] = '|'
                            grid.uniquelyDefinesRightBottomPipe(position) -> grid[x, y] = 'J'
                            grid.uniquelyDefinesRightTopPipe(position) -> grid[x, y] = '7'
                            grid.uniquelyDefinesLeftBottomPipe(position) -> grid[x, y] = 'L'
                            grid.uniquelyDefinesLeftTopPipe(position) -> grid[x, y] = 'F'
                            else -> currentModified = false
                        }
                        if (otherEnd != null) grid[otherEnd] = DAMAGED_TRACE
                        modified = modified || currentModified
                    }
                }
            }
        } while (modified)
        return grid
    }

    fun part1(inputGrid: Grid<Char>): Long {
        val grid = inputGrid.fillGridUniquely()
        return grid.calculateTime()
    }

    fun part2(inputGrid: Grid<Char>): Long {
        val grid = inputGrid.fillGridUniquely(singleLoop = true)
        val traceCount = grid.count { it != OBSTRUCTION }
        val start = Position(0, 0)

        fun dfs(from: Position, damaged: Position, walked: Int): Boolean {
            fun walkWith(pipe: Char): Boolean {
                grid[damaged] = pipe
                var first = from
                var second = damaged
                var length = walked
                while (second != start && grid[second] != DAMAGED_TRACE) {
                    val third = grid.nextAlongPipe(first, second) ?: return false
                    first = second
                    second = third
                    length++
                }
                return if (second == start) length == traceCount else dfs(first, second, length)
            }

            val closed = grid.partiallyDefinesHorizontalPipe(damaged) && walkWith('-') ||
                    grid.partiallyDefinesVerticalPipe(damaged) && walkWith('|') ||
                    grid.partiallyDefinesRightBottomPipe(damaged) && walkWith('J') ||
                    grid.partiallyDefinesRightTopPipe(damaged) && walkWith('7') ||
                    grid.partiallyDefinesLeftBottomPipe(damaged) && walkWith('L') ||
                    grid.partiallyDefinesLeftTopPipe(damaged) && walkWith('F')
            if (!closed) grid[damaged] = DAMAGED_TRACE
            return closed
        }

        var first = start
        var second = start + Position(1, 0)
        var length = 1
        while (second != start) {
            if (grid[second] == DAMAGED_TRACE) dfs(first, second, length)
            val third = grid.nextAlongPipe(first, second) ?: break
            first = second
            second = third
            length++
        }

        return grid.calculateTime()
    }

    companion object {
        const val OBSTRUCTION = '#'
        const val DAMAGED_TRACE = '.'
    }
}
