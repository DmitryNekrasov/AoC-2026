package day07

import kodvent.grid.Position
import kodvent.input.ints
import kotlin.math.roundToInt

class Day07 {
    data class Vec(val x: Double, val y: Double) {
        operator fun plus(o: Vec) = Vec(x + o.x, y + o.y)
        operator fun times(n: Double) = Vec(x * n, y * n)
    }

    data class Formula(val shift: Vec, val points: Map<String, Double>) {
        operator fun plus(o: Formula): Formula {
            val sum = points.toMutableMap()
            for ((name, k) in o.points) {
                sum[name] = (sum[name] ?: 0.0) + k
            }
            sum.values.removeAll { it == 0.0 }
            return Formula(shift + o.shift, sum)
        }

        operator fun times(n: Double) = Formula(shift * n, points.mapValues { it.value * n })
        operator fun minus(o: Formula) = this + o * -1.0
    }

    fun number(x: Int, y: Int) = Formula(Vec(x.toDouble(), y.toDouble()), emptyMap())

    fun unknown(name: String) = Formula(Vec(0.0, 0.0), mapOf(name to 1.0))

    fun solve(input: List<String>, needle: String): Position {
        val formulas = HashMap<String, Formula>()
        fun point(name: String) = formulas[name] ?: unknown(name)
        for (line in input) {
            val words = line.split(" ")
            val ints = line.ints()
            val equation = when {
                "is at" in line -> point(words[0]) - number(ints[0], ints[1])
                "from" in line -> point(words[0]) - point(words[4]) - number(ints[0], ints[1])
                else -> point(words[0]) * 2.0 - point(words[3]) - point(words[5])
            }
            val (p, k) = equation.points.entries.firstOrNull() ?: continue
            val formulaOfP = (equation - unknown(p) * k) * (-1 / k)
            for (entry in formulas) {
                val f = entry.value
                val kInF = f.points[p] ?: continue
                entry.setValue(f - unknown(p) * kInF + formulaOfP * kInF)
            }
            formulas[p] = formulaOfP
        }
        val answer = formulas.getValue(needle)
        return Position(answer.shift.x.roundToInt(), answer.shift.y.roundToInt())
    }
}
