package day05

class Day05 {
    fun part1(buttons: List<Button>): Long {
        val results = mutableSetOf<Long>()

        fun backtrack(index: Int, pushed: MutableList<Button>, display: Long) {
            results.add(display)
            if (index == buttons.size || pushed.size == 3) return
            pushed.add(buttons[index])
            backtrack(0, pushed, pushed.last().push(display))
            pushed.removeLast()
            backtrack(index + 1, pushed, display)
        }

        backtrack(0, mutableListOf(), 0L)

        return results.sum()
    }

    fun part2(buttons: List<Button>): Long {
        return buttons.size * 10L
    }
}
