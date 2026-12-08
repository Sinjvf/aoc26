package com.example.solutions

import com.example.ILogger
import java.lang.Math.sqrt

class DaySolution8(private val logger: ILogger) : DaySolution {
    override val part1 = object : DaySolutionPart {
        val sb = StringBuilder()
        private var longRes: Long = 0L
        var size: Int = 0
        var start: Int = 0

        override fun handleLine(inputStr: String, pos: Int) {
            when {
                inputStr.contains("Seed:") -> {
                    val s = inputStr.split(": ")
                    sb.append(s[1])
                }

                inputStr.contains("start:") -> {
                    val s = inputStr.split(": ")
                    start = s[1].toInt()
                }

                inputStr.contains("length:") -> {
                    val s = inputStr.split(": ")
                    size = s[1].toInt()
                }
            }
        }

        override fun obtainResult(): String {
            var n = 1

            while (sb.length < start + size) {
                val next = sb.toString().drop(n - 1).take(n).reversed()
                sb.append(next)
                println(sb.toString())
                n++
            }
            return sb.toString().drop(start - 1).take(size)

        }
    }
    override val part2 = object : DaySolutionPart {
        val sb = StringBuilder()
        private var longRes: Long = 0L
        var size: Int = 0
        var start: Long = 0

        override fun handleLine(inputStr: String, pos: Int) {
            when {
                inputStr.contains("Seed:") -> {
                    val s = inputStr.split(": ")
                    sb.append(s[1])
                }

                inputStr.contains("start:") -> {
                    val s = inputStr.split(": ")
                    start = s[1].toLong() + 100000000000000
                }

                inputStr.contains("length:") -> {
                    val s = inputStr.split(": ")
                    size = s[1].toInt()
                }
            }
        }

        override fun obtainResult(): String {
            val init = sb.length
            var step = ((-1 + kotlin.math.sqrt(1 + 8 * (start.toDouble()+size) - 4 * init))/2 +1).toInt()
            println("${step}")
            var needStep =(-1 + kotlin.math.sqrt(1 + 8 * (step.toDouble()*2) - 4 * init).toInt())/2+1
            println("$needStep")



            var n = 1

            while (n<=needStep) {
                val next = sb.toString().drop(n - 1).take(n).reversed()
                sb.append(next)
                n++
            }

            val len =init+ (step)*(step-1)/2
            val shift = (start - len).toInt()
            println("sh = $shift")

            val need = sb.toString().drop(step - 1).take(step).reversed()


            return need.drop(shift-1).take(size)
        }
    }
}
