package com.example.aoc26

import com.example.aoc26.util.Point2D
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
        assertEquals("1676", solution.part1.obtainResult())
    }

    @Test
    fun testPart2() {
        input6_2.forEachIndexed { index, line -> solution.part2.handleLine(line, index) }
        solution.part2.finish()
        assertEquals("38,52", solution.part2.obtainResult())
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
class DaySolution6Part2Test(
    private val input: String,
    private val anchorPositions: Map<Int, Point2D>,
    private val targetLightId: Int,
    private val expected: String,
) {
    @Test
    fun testPart2test() {
        val part = DaySolution6(TestLogger(), anchorPositions, targetLightId).part2
        input.lineSequence().forEachIndexed { index, line -> part.handleLine(line, index) }
        part.finish()
        assertEquals(expected, part.obtainResult())
    }

    companion object {
        @JvmStatic
        @Parameterized.Parameters(name = "{index}: light {2} expected {3}")
        fun cases() = part2Cases()
    }
}

private fun part1Cases() = listOf(
    arrayOf(lightConnectionsExample, "6"),
)

private fun part2Cases() = listOf(
    arrayOf(
        lightConnectionsExample,
        mapOf(1 to Point2D(11, 20), 2 to Point2D(10, 22), 3 to Point2D(12, 20)),
        7,
        "12,22",
    ),
)

private val lightConnectionsExample = """
    7-8
    6-9,8
    1-4,6
    5-7,6,2
    9-2,4
    3-1
    8-3
""".trimIndent()
