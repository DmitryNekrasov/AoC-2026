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
        val first = start + 100_000_000_000_000L
        return buildString {
            repeat(length) { i -> append(letterAt(seed, first + i)) }
        }
    }

    fun letterAt(seed: String, p: Long): Char {
        if (p <= seed.length) return seed[(p - 1).toInt()]
        var q = p - seed.length
        var n = 1L
        while (q > n) {
            q -= n
            n++
        }
        return letterAt(seed, 2 * n - q)
    }
}
