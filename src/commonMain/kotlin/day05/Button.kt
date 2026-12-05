package day05

sealed interface Button {
    fun push(display: Long): Long
}

class Number(val value: Int) : Button {
    override fun push(display: Long): Long {
        return display * 10 + value
    }
}

class Multiply(val value: Int) : Button {
    override fun push(display: Long): Long {
        return display * value
    }
}

class Divide(val value: Int) : Button {
    override fun push(display: Long): Long {
        return display / value
    }
}

class Replace(val from: Int, val to: Int) : Button {
    override fun push(display: Long): Long {
        var current = display
        val digits = mutableListOf<Int>()
        while (current > 0) {
            val digit = (current % 10).toInt()
            digits.add(if (digit == from) to else digit)
            current /= 10
        }
        var result = 0L
        for (digit in digits.asReversed()) {
            result = result * 10 + digit
        }
        return result
    }
}

object Backspace : Button {
    override fun push(display: Long): Long {
        return display / 10
    }
}

object Oct : Button {
    override fun push(display: Long): Long {
        return display.toString(8).toLong()
    }
}
