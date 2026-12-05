package day05

sealed interface Button {
    fun push(display: Long): Long
}

class Number(val value: Int) : Button {
    override fun push(display: Long): Long {
        return display * 10 + value
    }

    override fun toString(): String {
        return "[$value]"
    }
}

class Multiply(val value: Int) : Button {
    override fun push(display: Long): Long {
        return display * value
    }

    override fun toString(): String {
        return "[*$value]"
    }
}

class Divide(val value: Int) : Button {
    override fun push(display: Long): Long {
        return display / value
    }

    override fun toString(): String {
        return "[/$value]"
    }
}

class Replace(val from: Int, val to: Int) : Button {
    override fun push(display: Long): Long {
        if (display == 0L && from == 0) return to.toLong()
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

    override fun toString(): String {
        return "[\"$from->$to\"]"
    }
}

object Backspace : Button {
    override fun push(display: Long): Long {
        return display / 10
    }

    override fun toString(): String {
        return "[bksp]"
    }
}

object Oct : Button {
    override fun push(display: Long): Long {
        return display.toString(8).toLong()
    }

    override fun toString(): String {
        return "[oct]"
    }
}
