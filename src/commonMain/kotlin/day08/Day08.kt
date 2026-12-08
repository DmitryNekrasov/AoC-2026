package day08

class Day08 {
    fun part1(seed: String, start: Int, length: Int): String {
        val sb = StringBuilder(seed)
        var step = 0
        while (sb.length < start + length) {
            var i = step * 2
            repeat(step + 1) {
                sb.append(sb[i])
                i--
            }
            step++
        }
        return sb.substring(start - 1, start - 1 + length)
    }

    fun part2(seed: String, start: Int, length: Int): String {
        return seed
    }
}
