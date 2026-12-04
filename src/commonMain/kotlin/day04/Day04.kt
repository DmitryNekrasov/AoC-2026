package day04

class Day04 {
    fun minInstruction(s: String): Int {
        outer@ for (windowLen in 1..s.length) {
            val pattern = s.substring(0, windowLen).toCharArray()
            for (i in windowLen..s.lastIndex step windowLen) {
                for (j in 0..<windowLen) {
                    if (i + j == s.length) break
                    if (pattern[j] == '?' && s[i + j] != '?') pattern[j] = s[i + j]
                    if (!(s[i + j] == '?' || pattern[j] == s[i + j])) continue@outer
                }
            }
            return windowLen
        }
        return s.length
    }

    fun part1(input: List<String>): Int {
        return input.sumOf { minInstruction(it) }
    }

    fun part2(input: List<String>): Int {
        return minInstruction(input.joinToString(""))
    }
}
