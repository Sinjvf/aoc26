package com.example.aoc26

import com.example.solutions.DaySolution1
import org.junit.Assert.assertEquals
import org.junit.Test

class DaySolution1Test {
    private val solution = DaySolution1(TestLogger())

    @Test
    fun testPart1test() {
        test_input1_1.forEachIndexed { index, line -> solution.part1.handleLine(line, index) }
        solution.part1.finish()
        assertEquals(result1, solution.part1.obtainResult())
    }

    @Test
    fun testPart1() {
        input1_1.forEachIndexed { index, line -> solution.part1.handleLine(line, index) }
        solution.part1.finish()
        assertEquals("11420235", solution.part1.obtainResult())
    }

    @Test
    fun testPart2test() {
        test_input1_2.forEachIndexed { index, line -> solution.part2.handleLine(line, index) }
        solution.part2.finish()
        assertEquals(result2, solution.part2.obtainResult())
    }

    @Test
    fun testPart2() {
        input1_2.forEachIndexed { index, line -> solution.part2.handleLine(line, index) }
        solution.part2.finish()
        assertEquals("54025476", solution.part2.obtainResult())
    }

    private val test_input1_1 = """57
57
55
57
76
78
57
45
43
78
43
76
43
78
57
45
57
76
43
43
76""".split("\n")
    private val result1 = "186276"

    val test_input1_2 = test_input1_1//"""""".trimIndent().split("\n")
    private val result2 = "193050"
}
