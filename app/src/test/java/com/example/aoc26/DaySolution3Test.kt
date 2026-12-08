package com.example.aoc26

import com.example.solutions.DaySolution3
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.junit.runners.Parameterized

class DaySolution3Test {
    private val solution = DaySolution3(TestLogger())

    @Test
    fun testPart1() {
        input3_1.forEachIndexed { index, line -> solution.part1.handleLine(line, index) }
        solution.part1.finish()
        assertEquals("427", solution.part1.obtainResult())
    }

    @Test
    fun testPart2() {
        input3_2.forEachIndexed { index, line -> solution.part2.handleLine(line, index) }
        solution.part2.finish()
        assertEquals("2675", solution.part2.obtainResult())
    }
}

@RunWith(Parameterized::class)
class DaySolution3Part1Test(private val input: String, private val expected: String) {
    @Test
    fun testPart1test() {
        val part = DaySolution3(TestLogger()).part1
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
class DaySolution3Part2Test(private val input: String, private val expected: String) {
    @Test
    fun testPart2test() {
        val part = DaySolution3(TestLogger()).part2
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
        #...#
        .....
        .....
        .....
        #...#
        """.trimIndent(),
        "1",
    ),
    arrayOf(
        """
        .#..#
        .....
        .....
        .#..#
        .....
        """.trimIndent(),
        "1",
    ),
    arrayOf(
        """
        .....
        .....
        .##..
        .##..
        .....
        """.trimIndent(),
        "1",
    ),
    arrayOf(
        """
        #.###
        .##.#
        ##.##
        .#.#.
        .##.#
        """.trimIndent(),
        "1",
    ),
    arrayOf(
        """
        #..#
        .##.
        .##.
        #..#
        """.trimIndent(),
        "2",
    ),
    arrayOf(
        """
        #...#
        .....
        ..#.#
        .....
        #.#.#
        """.trimIndent(),
        "2",
    ),
    arrayOf(
        """
        #...#..
        .......
        ..#...#
        .......
        #...#..
        .......
        ..#...#
        """.trimIndent(),
        "2",
    ),
    arrayOf(
        """
        .##..
        .##.#
        .....
        #.##.
        ..##.
        """.trimIndent(),
        "2",
    ),
    arrayOf(
        """
        #.#.#
        .....
        #.#.#
        .....
        #.#.#
        """.trimIndent(),
        "5",
    ),
    arrayOf(
        """
        #####
        #####
        #####
        #####
        #####
        """.trimIndent(),
        "30",
    ),
)

private fun part2Cases() = listOf(
    arrayOf(
        """
        #...#
        .....
        .....
        .....
        #...#
        """.trimIndent(),
        "1",
    ),
    arrayOf(
        """
        .#...
        ....#
        .....
        #....
        ...#.
        """.trimIndent(),
        "1",
    ),
    arrayOf(
        """
        ..#..
        .....
        #...#
        .....
        ..#..
        """.trimIndent(),
        "1",
    ),
    arrayOf(
        """
        ....#..
        .......
        #......
        .......
        ......#
        .......
        ..#....
        """.trimIndent(),
        "1",
    ),
    arrayOf(
        """
        #..#..#
        .......
        .......
        #..#..#
        .......
        .......
        #..#..#
        """.trimIndent(),
        "6",
    ),
    arrayOf(
        """
        ..#....
        ....#..
        .#....#
        ...#...
        #....#.
        ..#....
        ....#..
        """.trimIndent(),
        "6",
    ),
    arrayOf(
        """
        #.###
        .##.#
        ##.##
        .#.#.
        .##.#
        """.trimIndent(),
        "5",
    ),
    arrayOf(
        """
        #######
        #######
        #######
        #######
        #######
        #######
        #######
        """.trimIndent(),
        "196",
    ),
)
