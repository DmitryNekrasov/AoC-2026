package day12

class Day12 {
    fun part1(rooms: Map<Char, Room>): Long {
        return rooms.size.toLong()
    }

    fun part2(rooms: Map<Char, Room>): Long {
        return rooms.size * 10L
    }
}
