package day02

class Day02 {
    fun part1(program: String): Int {
        val pattern = "roygbvroygbv"
        val distances = mutableMapOf<String, Int>()
        for (i in 0..<pattern.length / 2) {
            for (j in i + 1..i + pattern.length / 2) {
                distances["${pattern[i]}${pattern[j]}"] = j - i
            }
        }
        return "r$program".zipWithNext().sumOf { (from, to) -> distances["$from$to"]!! }
    }

    fun part2(program: String): Int {
        return program.length * 10
    }
}
