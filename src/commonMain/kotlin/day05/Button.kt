package day05

sealed interface Button {
    fun push(display: Int): Int
}

class Number(val value: Int) : Button {
    override fun push(display: Int): Int {
        return display * 10 + value
    }

    override fun toString(): String {
        return "[$value]"
    }
}

class Multiply(val value: Int) : Button {
    override fun push(display: Int): Int {
        return display * value
    }

    override fun toString(): String {
        return "[*$value]"
    }
}

class Divide(val value: Int) : Button {
    override fun push(display: Int): Int {
        return display / value
    }

    override fun toString(): String {
        return "[/$value]"
    }
}

class Replace(val from: Int, val to: Int) : Button {
    override fun push(display: Int): Int {
        if (display == 0 && from == 0) return to
        var current = display
        val digits = mutableListOf<Int>()
        while (current > 0) {
            val digit = (current % 10)
            digits.add(if (digit == from) to else digit)
            current /= 10
        }
        var result = 0
        for (digit in digits.asReversed()) {
            result = result * 10 + digit
        }
        return result
    }

    override fun toString(): String {
        return "[\"$from->$to\"]"
    }
}

object Backspace : Button {
    override fun push(display: Int): Int {
        return display / 10
    }

    override fun toString(): String {
        return "[bksp]"
    }
}

object Oct : Button {
    override fun push(display: Int): Int {
        return display.toString(8).toInt()
    }

    override fun toString(): String {
        return "[oct]"
    }
}
