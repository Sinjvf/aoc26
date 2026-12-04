package com.example.solutions

import com.example.ILogger

class DaySolution4(private val logger: ILogger) : DaySolution {
    override val part1 = object : DaySolutionPart {
        private var longRes: Long = 0L

        override fun handleLine(inputStr: String, pos: Int) {
            for (i in 1..<inputStr.length) {
                if (checkLoop(inputStr, i)) {
                    longRes +=i
                    println("$i $inputStr  ")
                    return
                }
            }
            longRes+=inputStr.length
        }

        override fun obtainResult(): String {
            return longRes.toString()
        }
    }
    override val part2 = object : DaySolutionPart {
        private val  sb = StringBuilder()

        override fun handleLine(inputStr: String, pos: Int) {
            sb.append(inputStr)
        }
        override fun obtainResult(): String {
            val inputStr = sb.toString()
            for (i in 1..<inputStr.length) {
                if (checkLoop(inputStr, i)) {
                    println("$i $inputStr  ")
                    return i.toString()
                }
            }
            return inputStr.length.toString()
        }
    }
}


fun checkLoop(input: String, size: Int): Boolean {
    var i = 1
    var example = input.take(size)
    var newInp = input
    while (newInp.length>=size) {
        try {
            val next = newInp.take(size)
            val strEq = next.eq(example)
        //    println("next = $next, example = $example, res = $strEq")
            if (!strEq.first) return false
            example = strEq.second
            newInp = newInp.drop(size)
            if (newInp.length < size) return newInp.eq(example).first
        } catch (e: Throwable) {
            break
        }

        i++
    }
    return true
}

fun String.eq(other: String):Pair<Boolean, String> {

    val res = this.mapIndexed { index, ch ->
        val charEq = ch.eq(other[index])
        if (!charEq.first) return false to other
        return@mapIndexed charEq.second
    }.joinToString("")
    return true to res
}

fun Char.eq(other: Char):Pair<Boolean, Char>{
if (this=='?') return true to other
    if(other=='?') return true to this
    return (this == other) to other
}

