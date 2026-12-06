package day06

import kotlin.math.sqrt

class Day06 {
    private fun HashMap<Int, MutableSet<Int>>.getStart(): Int {
        for ((start, set) in this) {
            if (set.size == 2) {
                return start
            }
        }
        error("Should not reach here")
    }

    private fun HashMap<Int, MutableSet<Int>>.removePerimeter(perimeter: Set<Int>) {
        for (perimeterVertex in perimeter) {
            this.remove(perimeterVertex)
        }
        for (set in this.values) {
            val copy = set.toList()
            for (vertex in copy) {
                if (vertex in perimeter) {
                    set.remove(vertex)
                }
            }
        }
    }

    private fun List<List<Int>>.getGraph(): HashMap<Int, MutableSet<Int>> {
        val graph = HashMap<Int, MutableSet<Int>>()
        for (line in this) {
            val from = line.first()
            for (i in 1..line.lastIndex) {
                val to = line[i]
                graph.getOrPut(from) { mutableSetOf() }.add(to)
                graph.getOrPut(to) { mutableSetOf() }.add(from)
            }
        }
        return graph
    }

    private fun findShift(
        candidates: List<List<Pair<Int, Int>>>,
        originalPositions: List<Pair<Int, Int>>,
    ): Pair<Int, Int> {
        val (firstX, firstY) = originalPositions.first()
        val shifts = HashSet<Pair<Int, Int>>()
        for ((x, y) in candidates.first()) {
            val dx = firstX - x
            val dy = firstY - y
            val fitsAll = candidates.indices.all { i ->
                val (originalX, originalY) = originalPositions[i]
                (originalX - dx to originalY - dy) in candidates[i]
            }
            if (fitsAll) {
                shifts += dx to dy
            }
        }
        return shifts.single()
    }

    fun part1(input: List<List<Int>>): Int {
        val graph = input.getGraph()
        val perimeter = LinkedHashSet<Int>()

        fun markPerimeter(from: Int) {
            if (graph[from]!!.size == 4) return
            perimeter.add(from)
            for (to in graph[from]!!) {
                if (to !in perimeter) {
                    markPerimeter(to)
                }
            }
        }

        repeat(sqrt(graph.size.toDouble()).toInt() / 2) {
            perimeter.clear()
            markPerimeter(graph.getStart())
            graph.removePerimeter(perimeter)
        }
        return graph.keys.single()
    }

    private fun calculateCandidates(input: List<List<Int>>, key: Int): List<Pair<Int, Int>> {
        val graph = input.getGraph()
        val perimeter = LinkedHashSet<Int>()

        val width = sqrt(graph.size.toDouble()).toInt()
        repeat(width / 2) { level ->
            perimeter.clear()
            var levelOfKey = -1


            fun markPerimeter(from: Int) {
                if (graph[from]!!.size == 4) return
                if (from == key) {
                    levelOfKey = level
                }
                perimeter.add(from)
                for (to in graph[from]!!) {
                    if (to !in perimeter) {
                        markPerimeter(to)
                    }
                }
            }

            val start = graph.getStart()
            markPerimeter(start)
            if (levelOfKey == level) {
                val quarter = perimeter.size / 4
                val lists = List(4) { mutableListOf<Int>() }
                for ((i, value) in perimeter.withIndex()) {
                    lists[i / quarter] += value
                }
                var flatIndex = -1
                for (list in lists) {
                    val index = list.indexOf(key)
                    if (index != -1) {
                        flatIndex = index
                        break
                    }
                }
                val oppositeIndex = quarter - flatIndex
                val x1 = level + flatIndex
                val x2 = level + oppositeIndex
                val y1 = level + flatIndex
                val y2 = level + oppositeIndex

                val oppositeLevel = width - 1 - level
                val candidates = listOf(
                    x1 to level, x2 to level, x1 to oppositeLevel, x2 to oppositeLevel,
                    level to y1, level to y2, oppositeLevel to y1, oppositeLevel to y2
                )

                return candidates
            }

            graph.removePerimeter(perimeter)
        }
        error("Should not reach here")
    }

    fun part2(input: List<List<Int>>): List<String> {
        val shift = findShift(
            listOf(1, 2, 3).map { calculateCandidates(input, key = it) },
            listOf(47 to 30, 29 to 59, 56 to 35),
        )
        val (dx, dy) = shift
        val candidates = calculateCandidates(input, 2026)
        val shiftedCandidates = candidates.map { (x, y) -> x + dx to y + dy }
        return shiftedCandidates.map { (x, y) -> "($x,$y)" }
    }
}
