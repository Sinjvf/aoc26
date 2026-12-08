package com.example.aoc26

import com.example.solutions.DaySolution5
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.Parameterized

class DaySolution5Test {
    private val solution = DaySolution5(TestLogger())

    @Test
    fun testPart1() {
        input5_1.forEachIndexed { index, line -> solution.part1.handleLine(line, index) }
        solution.part1.finish()
        assertEquals("19411", solution.part1.obtainResult())
    }

    @Test
    fun testPart2() {
        input5_2.forEachIndexed { index, line -> solution.part2.handleLine(line, index) }
        solution.part2.finish()
        assertEquals("40602650", solution.part2.obtainResult())
    }
}

@RunWith(Parameterized::class)
class DaySolution5Part1Test(private val input: String, private val expected: String) {
    @Test
    fun testPart1test() {
        val part = DaySolution5(TestLogger()).part1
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
class DaySolution5Part2Test(private val input: String, private val expected: String) {
    @Test
    fun testPart2test() {
        val part = DaySolution5(TestLogger()).part2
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
    arrayOf(microwaveButtonsExample, "4268"),
)

private fun part2Cases() = listOf(
    arrayOf(microwaveButtonsExample, "35332647"),
)

private const val microwaveButtonsExample = "[9] [*9] [/2] [1->9] [oct] [bksp]"
