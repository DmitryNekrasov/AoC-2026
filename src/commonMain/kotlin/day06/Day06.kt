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

    fun part1(input: List<List<Int>>): Int {
        val graph = input.getGraph()
        val perimeter = HashSet<Int>()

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

    fun part2(input: List<List<Int>>): Int {
        return input.size * 10
    }
}
