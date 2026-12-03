package com.example.solutions

import com.example.ILogger
import kotlin.collections.set

class DaySolution2(private val logger: ILogger) : DaySolution {
    override val part1 = object : DaySolutionPart {
        private var longRes: Long = 0L

        override fun handleLine(inputStr: String, pos: Int) {
            val arr = inputStr.map { it.toRemainder() }
            longRes = 0

            var prev = 0
            for (i in arr.indices) {
                longRes += length(prev = prev, next = arr[i])
                prev = arr[i]
            }
        }

        override fun obtainResult(): String {
            return longRes.toString()
        }
    }
    override val part2 = object : DaySolutionPart {
        private var longRes: Long = 0L

        override fun handleLine(inputStr: String, pos: Int) {

            val arr = inputStr.map { it.toRemainder() }
            longRes = 0
            val map = mutableMapOf<Int, Int>()
            arr.forEach { map[it] = map.getOrElse(it, { 0 }) + 1 }

            var prev = 0
            for (i in arr.indices) {
                val next = map.keys.maxBy { length(prev, it) }
                longRes += length(prev = prev, next = next)
                if (map[next]!! > 1) map[next] = map[next]!! - 1
                else map.remove(next)
                prev = next
            }
        }

        override fun obtainResult(): String {
            return longRes.toString()
        }
    }

    fun Char.toRemainder() = when (this) {
        'r' -> 6
        'o' -> 1
        'y' -> 2
        'g' -> 3
        'b' -> 4
        'v' -> 5
        else -> 0
    }

    fun length(prev: Int, next: Int) = if (next > prev) {
        next - prev
    } else {
        6 + next - prev
    }
}
