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

    fun part2(input: List<List<Int>>): Int {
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

        val width = sqrt(graph.size.toDouble()).toInt()
        repeat(width / 2) { level ->
            perimeter.clear()
            val key = 2026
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
                println("LEVEL: $level")
                println("perimeter = $perimeter")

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
                        println(list)
                        break
                    }
                }
                val oppositeIndex = quarter - flatIndex
                val x1 = level + flatIndex
                val x2 = level + oppositeIndex
                val y1 = level + flatIndex
                val y2 = level + oppositeIndex
                println("x1 = $x1, x2 = $x2, y1 = $y1, y2 = $y2")

                val oppositeLevel = width - 1 - level
                val candidates = listOf(
                    x1 to level, x2 to level, x1 to oppositeLevel, x2 to oppositeLevel,
                    level to y1, level to y2, oppositeLevel to y1, oppositeLevel to y2
                )
                println(candidates)

//                println("flatIndex = $flatIndex")
//                println("oppositeIndex = $oppositeIndex")
            }

            graph.removePerimeter(perimeter)
        }

        return input.size * 10
    }
}
