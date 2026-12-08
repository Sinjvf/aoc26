package com.example.aoc26

import com.example.solutions.DaySolution2
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.Parameterized

class DaySolution2Test {
    private val solution = DaySolution2(TestLogger())

    @Test
    fun testPart1() {
        input2_1.forEachIndexed { index, line -> solution.part1.handleLine(line, index) }
        solution.part1.finish()
        assertEquals("3270", solution.part1.obtainResult())
    }

    @Test
    fun testPart2() {
        input2_2.forEachIndexed { index, line -> solution.part2.handleLine(line, index) }
        solution.part2.finish()
        assertEquals("5431", solution.part2.obtainResult())
    }
}

@RunWith(Parameterized::class)
class DaySolution2Part1Test(private val input: String, private val expected: String) {
    @Test
    fun testPart1test() {
        val part1 = DaySolution2(TestLogger()).part1
        input.lineSequence().forEachIndexed { index, line -> part1.handleLine(line, index) }
        part1.finish()
        assertEquals(expected, part1.obtainResult())
    }

    companion object {
        @JvmStatic
        @Parameterized.Parameters(name = "{index}: {0} → {1}")
        fun cases() = listOf(
            arrayOf("obbvb", "16"),
            arrayOf("roygbv", "11"),
            arrayOf("vbgyor", "30"),
            arrayOf("vvvvvv", "35"),
        )
    }
}

@RunWith(Parameterized::class)
class DaySolution2Part2Test(private val input: String, private val expected: String) {
    @Test
    fun testPart2test() {
        val part2 = DaySolution2(TestLogger()).part2
        input.lineSequence().forEachIndexed { index, line -> part2.handleLine(line, index) }
        part2.finish()
        assertEquals(expected, part2.obtainResult())
    }

    companion object {
        @JvmStatic
        @Parameterized.Parameters(name = "{index}: {0} → {1}")
        fun cases() = listOf(
            arrayOf("rybryb", "32"),
            arrayOf("vrvbvg", "33"),
            arrayOf("groovyyoyo", "55"),
            arrayOf("roygbvroygbvroygbv", "103"),
        )
    }
}
