package com.example.solutions

import com.example.ILogger

class DaySolution1(private val logger: ILogger) : DaySolution {
    override val part1 = object : DaySolutionPart {
        private var longRes: Long = 0L
        private var map: MutableMap<Int, Int> = mutableMapOf()

        override fun handleLine(inputStr: String, pos: Int) {
            val num = inputStr.toInt()
            map[num] = map.getOrElse(num, { 0 }) + 1
        }

        override fun obtainResult(): String {
            longRes = map.entries.toList()
                .sortedByDescending { it.value }
                .take(3)
                .fold(1) { res, n -> res * n.key }
            return longRes.toString()
        }
    }
    override val part2 = object : DaySolutionPart {
        private var longRes: Long = 0L
        private var map: MutableMap<Int, Int> = mutableMapOf()

        override fun handleLine(inputStr: String, pos: Int) {
            val num = inputStr.toInt()
            map[num] = map.getOrElse(num, { 0 }) + 1
        }

        override fun obtainResult(): String {
            longRes = map.entries.toList()
                .sortedBy { it.value }
                .take(3)
                .fold(1) { res, n -> res * n.key }
            return longRes.toString()
        }
    }
}
