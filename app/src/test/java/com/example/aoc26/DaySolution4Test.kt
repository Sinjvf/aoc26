package com.example.aoc26

import com.example.solutions.DaySolution4
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.Parameterized

class DaySolution4Test {
    private val solution = DaySolution4(TestLogger())

    @Test
    fun testPart1() {
        input4_1.forEachIndexed { index, line -> solution.part1.handleLine(line, index) }
        solution.part1.finish()
        assertEquals("8148", solution.part1.obtainResult())
    }

    @Test
    fun testPart2() {
        input4_2.forEachIndexed { index, line -> solution.part2.handleLine(line, index) }
        solution.part2.finish()
        assertEquals("1705", solution.part2.obtainResult())
    }
}

@RunWith(Parameterized::class)
class DaySolution4Part1Test(private val input: String, private val expected: String) {
    @Test
    fun testPart1test() {
        val part = DaySolution4(TestLogger()).part1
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
class DaySolution4Part2Test(private val input: String, private val expected: String) {
    @Test
    fun testPart2test() {
        val part = DaySolution4(TestLogger()).part2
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
    arrayOf("rgbrgbrgbr", "3"),
    arrayOf("?rv", "2"),
    arrayOf("o??v???y", "5"),
    arrayOf("??bg?v??", "4"),
    arrayOf("??b?????", "1"),
    arrayOf("???", "1"),
    arrayOf(
        """
        rgbrgbrgbr
        ?rv
        o??v???y
        ??bg?v??
        ??b?????
        ???
        """.trimIndent(),
        "16",
    ),
)

private fun part2Cases() = listOf(
    arrayOf(
        """
        rro??
        ?g
        ?g???
        ??r?????
        ??g?
        ??
        yy?v?o
        ???v
        b?g??
        ?y??v?or
        ????r?o
        ??
        ?????
        ?r??v?r
        """.trimIndent(),
        "16",
    ),
)
