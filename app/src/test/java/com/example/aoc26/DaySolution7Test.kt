package com.example.aoc26

import com.example.solutions.DaySolution7
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.Parameterized

class DaySolution7Test {
    private val solution = DaySolution7(TestLogger())

    @Test
    fun testPart1() {
        input7_1.forEachIndexed { index, line -> solution.part1.handleLine(line, index) }
        solution.part1.finish()
        assertEquals("", solution.part1.obtainResult())
    }

    @Test
    fun testPart2() {
        input7_2.forEachIndexed { index, line -> solution.part2.handleLine(line, index) }
        solution.part2.finish()
        assertEquals("", solution.part2.obtainResult())
    }
}

@RunWith(Parameterized::class)
class DaySolution7Part1Test(private val input: String, private val expected: String) {
    @Test
    fun testPart1test() {
        val part = DaySolution7(TestLogger()).part1
        input.lineSequence().forEachIndexed { index, line -> part.handleLine(line, index) }
        part.finish()
        assertEquals(expected, part.obtainResult())
    }

    companion object {
        @JvmStatic
        @Parameterized.Parameters(name = "{index}: expected {1}")
        fun cases() = part1Cases()
    }
}

@RunWith(Parameterized::class)
class DaySolution7Part2Test(private val input: String, private val expected: String) {
    @Test
    fun testPart2test() {
        val part = DaySolution7(TestLogger()).part2
        input.lineSequence().forEachIndexed { index, line -> part.handleLine(line, index) }
        part.finish()
        assertEquals(expected, part.obtainResult())
    }

    companion object {
        @JvmStatic
        @Parameterized.Parameters(name = "{index}: expected {1}")
        fun cases() = part2Cases()
    }
}

private fun part1Cases() = listOf(
    arrayOf(
        """
        A is at 10606,13707
        B is +17,-161 from A
        C is -91,+60 from D
        E is at 10379,13888
        G is +0,-0 from H
        SHOVEL is between F and C
        F is at 9960,13817
        D is between E and B
        """.trimIndent(),
        "10185,13797",
    ),
)

private fun part2Cases() = part1Cases()
