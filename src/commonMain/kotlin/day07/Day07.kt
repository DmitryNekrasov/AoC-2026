package day07

import kodvent.grid.Position
import kodvent.input.ints

class Day07 {
    fun part1(input: List<String>): Position {
        val known = HashMap<String, Position>()
        val unknown = input.toMutableSet()

        while ("SHOVEL" !in known) {
            for (line in unknown.toList()) {
                if ("is at" in line) {
                    val id = line.split(" ")[0]
                    val (x, y) = line.ints()
                    known[id] = Position(x, y)
                    unknown.remove(line)
                } else if ("from" in line) {
                    val (id, fromId) = line.split(" ").let { it.first() to it.last() }
                    if (fromId in known) {
                        val (dx, dy) = line.ints()
                        known[id] = known[fromId]!! + Position(dx, dy)
                        unknown.remove(line)
                    }
                } else {
                    val (id, left, right) = line.split(" ").let { listOf(it.first(), it[it.lastIndex - 2], it.last()) }
                    if (left in known && right in known) {
                        val posX2 = known[left]!! + known[right]!!
                        known[id] = Position(posX2.x / 2, posX2.y / 2)
                        unknown.remove(line)
                    }
                }
            }
        }

        return known["SHOVEL"]!!
    }

    fun part2(input: List<String>): Int {
        return input.size * 10
    }
}
