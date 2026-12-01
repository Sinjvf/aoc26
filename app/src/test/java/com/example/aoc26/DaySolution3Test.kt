package com.example.aoc26

import com.example.solutions.DaySolution3
import org.junit.Assert.assertEquals
import org.junit.Test

class DaySolution3Test {
    private val solution = DaySolution3(TestLogger())

    @Test
    fun testPart1test() {
        test_input3_1.forEachIndexed { index, line -> solution.part1.handleLine(line, index) }
        solution.part1.finish()
        assertEquals(result1, solution.part1.obtainResult())
    }

    @Test
    fun testPart1() {
        input3_1.forEachIndexed { index, line -> solution.part1.handleLine(line, index) }
        solution.part1.finish()
        assertEquals("", solution.part1.obtainResult())
    }

    @Test
    fun testPart2test() {
        test_input3_2.forEachIndexed { index, line -> solution.part2.handleLine(line, index) }
        solution.part2.finish()
        assertEquals(result2, solution.part2.obtainResult())
    }

    @Test
    fun testPart2() {
        input3_2.forEachIndexed { index, line -> solution.part2.handleLine(line, index) }
        solution.part2.finish()
        assertEquals("", solution.part2.obtainResult())
    }

    private val test_input3_1 = """""".split("\n")
    private val result1 = ""

    private val test_input3_2 = test_input3_1//"""""".split("\n")
    private val result2 = ""
}
