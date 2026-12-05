package day05

class Day05 {
    fun part1(buttons: List<Button>): Int {
        val results = mutableSetOf<Int>()

        fun backtrack(index: Int, pushedCount: Int, display: Int) {
            results.add(display)
            if (index == buttons.size || pushedCount == 3) return
            val displayAfterPush = buttons[index].push(display)
            backtrack(0, pushedCount + 1, displayAfterPush)
            backtrack(index + 1, pushedCount, display)
        }

        backtrack(0, 0, 0)

        return results.sum()
    }

    fun part2(buttons: List<Button>): Int {
        val results = mutableSetOf<Int>()

        fun backtrack(index: Int, display: Int) {
            results.add(display)
            if (index == buttons.size) return
            val displayAfterPush = buttons[index].push(display)
            if (displayAfterPush < 10_000L && displayAfterPush !in results) {
                backtrack(0, displayAfterPush)
            }
            backtrack(index + 1, display)
        }

        backtrack(0, 0)

        return results.sum()
    }
}
