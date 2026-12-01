package com.example.aoc26

import com.example.solutions.DaySolution12
import org.junit.Assert.assertEquals
import org.junit.Test

class DaySolution12Test {
    private val solution = DaySolution12(TestLogger())

    @Test
    fun testPart1test() {
        test_input12_1.forEachIndexed { index, line -> solution.part1.handleLine(line, index) }
        solution.part1.finish()
        assertEquals(result1, solution.part1.obtainResult())
    }

    @Test
    fun testPart1() {
        input12_1.forEachIndexed { index, line -> solution.part1.handleLine(line, index) }
        solution.part1.finish()
        assertEquals("", solution.part1.obtainResult())
    }

    @Test
    fun testPart2test() {
        test_input12_2.forEachIndexed { index, line -> solution.part2.handleLine(line, index) }
        solution.part2.finish()
        assertEquals(result2, solution.part2.obtainResult())
    }

    @Test
    fun testPart2() {
        input12_2.forEachIndexed { index, line -> solution.part2.handleLine(line, index) }
        solution.part2.finish()
        assertEquals("", solution.part2.obtainResult())
    }

    private val test_input12_1 = """""".split("\n")
    private val result1 = ""

    private val test_input12_2 = test_input12_1//"""""".split("\n")
    private val result2 = ""
}
