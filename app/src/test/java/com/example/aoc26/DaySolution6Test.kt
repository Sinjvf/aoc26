package com.example.aoc26

import com.example.solutions.DaySolution6
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.Parameterized

class DaySolution6Test {
    private val solution = DaySolution6(TestLogger())

    @Test
    fun testPart1() {
        input6_1.forEachIndexed { index, line -> solution.part1.handleLine(line, index) }
        solution.part1.finish()
        assertEquals("", solution.part1.obtainResult())
    }

    @Test
    fun testPart2() {
        input6_2.forEachIndexed { index, line -> solution.part2.handleLine(line, index) }
        solution.part2.finish()
        assertEquals("", solution.part2.obtainResult())
    }
}

@RunWith(Parameterized::class)
class DaySolution6Part1Test(private val input: String, private val expected: String) {
    @Test
    fun testPart1test() {
        val part = DaySolution6(TestLogger()).part1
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
class DaySolution6Part2Test(private val input: String, private val expected: String) {
    @Test
    fun testPart2test() {
        val part = DaySolution6(TestLogger()).part2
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

private fun part1Cases() = listOf<Array<String>>()

private fun part2Cases() = listOf<Array<String>>()
