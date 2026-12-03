package com.example.solutions

import com.example.ILogger
import com.example.aoc26.util.Matrix

class DaySolution3(private val logger: ILogger) : DaySolution {
    override val part1 = object : DaySolutionPart {
        private var longRes: Long = 0L
        val matrix = Matrix<Node>()

        override fun handleLine(inputStr: String, pos: Int) {
            matrix.addRaw(pos, inputStr.map { it.toNode() })
        }

        override fun obtainResult(): String {
            for (i in 0..<matrix.xSize) {
                for (j in 0..<matrix.ySize) {
                    var s = 1
                    while (s + i < matrix.xSize && s + j < matrix.ySize) {
                        if (check(matrix, i, j, s)) {
                            longRes++
                        }
                        s++

                    }
                }
            }
            return longRes.toString()
        }
    }

    override val part2 = object : DaySolutionPart {
        private var longRes: Long = 0L
        val matrix = Matrix<Node>()

        override fun handleLine(inputStr: String, pos: Int) {
            matrix.addRaw(pos, inputStr.map { it.toNode() })
        }

        override fun obtainResult(): String {

            for (j in 0..<matrix.ySize) {
                for (i in 0..<matrix.xSize) {
                    var s = 1
                    if (!matrix.get(i, j).isTree()) continue
                    while (s + i < matrix.xSize && s + j < matrix.ySize) {
                        if (check(matrix, i, j, s)) {
                            longRes++
                        }
                        s++
                    }
                    var si = 1
                    while (si +i  < matrix.xSize) {
                        var sj = 1
                        while (sj <= i) {
                            if(check2(matrix, i, j, si, sj)){longRes++}
                            sj++
                        }
                        si++
                    }
                }
            }
            return longRes.toString()
        }
    }
}

fun check(m: Matrix<Node>, i: Int, j: Int, s: Int): Boolean {
    return m.get(i, j).isTree()
            && m.get(i + s, j).isTree()
            && m.get(i, j + s).isTree()
            && m.get(i + s, j + s).isTree()
}

fun check2(m: Matrix<Node>, i: Int, j: Int, si: Int, sj: Int): Boolean {
    return try {
        (m.get(i, j).isTree()
                && m.get(i + si, j + sj).isTree()
                && m.get(i - sj, j + si).isTree()
                && m.get(i - sj + si, j + si + sj).isTree())
    } catch (e: Throwable) {
        return false
    }
}

sealed class Node(
    val char: Char

) {
    fun isTree() = this is Tree
    override fun toString(): String {
        return char.toString()
    }
}

class Tree : Node('#')
class Space : Node('.')

fun Char.toNode() = if (this == '#') Tree() else Space()
