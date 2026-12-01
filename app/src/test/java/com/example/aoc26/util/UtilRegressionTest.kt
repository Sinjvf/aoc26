package com.example.aoc26.util

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class UtilRegressionTest {
    @Test
    fun weightedSearchRelaxesDiscoveredVerticesAndKeepsHeuristicOutOfCost() {
        val edges = mapOf("A" to listOf("B" to 10L, "C" to 1L), "C" to listOf("B" to 1L))
        val graph = object : Graph<String, LongGraphData> {
            override fun next(data: NodesWithData<String, LongGraphData>) =
                edges[data.node].orEmpty().map { (node, weight) ->
                    NodesWithData(data.node, node, LongGraphData(weight))
                }
        }

        val path = graph.search(
            "A", LongGraphData(0), isFinish = { it.node == "B" },
            heuristic = { LongGraphData(if (it.node == "C") 1 else 0) }
        ).path()!!

        assertEquals(listOf("A", "C", "B"), path.path)
        assertEquals(2L, path.cost.getLong())
    }

    @Test
    fun loopDetectionComparesTheEntireRepeatedBlock() {
        val values = listOf(8, 9, 1, 2, 3, 1, 4, 3, 1, 4, 3, 1)
        val compute = { source: Iterator<Int> ->
            val value = source.next()
            object : LoopRes {
                override fun getInt() = value
            }
        }
        val prefix = values.iterator()
        assertEquals(-1, findLoopSize({ compute(prefix) }, 9).begin)

        val source = values.iterator()
        val loop = findLoopSize({ compute(source) }, values.size)
        assertEquals(4, loop.begin)
        assertEquals(3, loop.size)
    }

    @Test
    fun rectangleChecksBothBoundsAndAreaListReturnsBoolean() {
        val area = RectArea(0L..2L, 0L..2L)

        assertTrue(area.contains(1.0, 1.0))
        assertTrue(area.contains(2.0, 0.0))
        assertFalse(area.contains(-1.0, -1.0))
        assertFalse(area.contains(3.0, 1.0))
        assertTrue(Point2D(1, 1).inside(listOf(area)))
        assertFalse(Point2D(3, 1).inside(listOf(area)))
    }

    @Test
    fun binarySearchRejectsMissingElementsAndKeepsThresholdSemantics() {
        val more = SearchResultType.MORE
        val less = SearchResultType.LESS
        val threshold = SearchResultType.MORE_OR_EQUAL
        val upperThreshold = SearchResultType.LESS_OR_EQUAL

        assertEquals(2, binarySearch(2 to less, 2 to more) { SearchResultType.EQUAL })
        assertEquals(3, binarySearch(0 to upperThreshold, 7 to more) {
            if (it <= 3) upperThreshold else more
        })
        assertEquals(-1, binarySearch(0 to more, 1 to more) { more })
        assertEquals(-1, binarySearch(0 to less, 1 to more) { less })
        assertEquals(3, binarySearch(0 to less, 7 to threshold) { if (it < 3) less else threshold })
        assertEquals(
            Int.MAX_VALUE - 1,
            binarySearch((Int.MAX_VALUE - 4) to less, Int.MAX_VALUE to more) {
                if (it == Int.MAX_VALUE - 1) SearchResultType.EQUAL else less
            }
        )
    }

    @Test
    fun matrixVisitsBothDiagonalDirectionsAndKeepsDimensionsOnOverwrite() {
        val matrix = Matrix(1, 3) { point: Point2D -> point.y }
        val diagonals = mutableListOf<List<Int>>()
        matrix.onEachDiagonal { diagonals.add(it) }

        assertEquals(mapOf(0 to 2, 1 to 2, 2 to 2), diagonals.flatten().groupingBy { it }.eachCount())
        matrix.addRaw(0, listOf(7))
        assertEquals(3, matrix.ySize)
        assertEquals(listOf(7, 1, 2), matrix.getCol(0))

        val wide = Matrix(3, 1, 0)
        wide.addColumn(0, listOf(7))
        assertEquals(3, wide.xSize)
    }

    @Test(timeout = 1000)
    fun rangeMergingSkipsEmptySlotsAndAvoidsWrappingAroundLongBounds() {
        assertFalse(containsRanges(LongRange.EMPTY, 1L..3L))
        assertFalse(containsRanges(Long.MAX_VALUE..Long.MAX_VALUE, Long.MIN_VALUE..Long.MIN_VALUE))
        val ranges = mutableListOf(1L..3L, 7L..8L, 4L..6L)
        orRanges(ranges)
        assertEquals(listOf(1L..8L, LongRange.EMPTY, LongRange.EMPTY), ranges)
    }

    @Test(timeout = 1000)
    fun gcdAndLcmSupportZeroSignsAndLargeCommonFactors() {
        assertEquals(5L, gcd(0L, 5L))
        assertEquals(6L, gcd(-54L, 24L))
        assertEquals(0L, lcm(0L, 0L))
        assertEquals(42L, lcm(-21L, 6L))
        assertEquals(Long.MAX_VALUE, lcm(Long.MAX_VALUE, Long.MAX_VALUE))
    }

    @Test
    fun polygonFillsInteriorBorderAndExteriorFromEitherInputFormat() {
        val vertices = listOf(
            Point2D(-1, -1), Point2D(3, -1), Point2D(3, 1),
            Point2D(1, 1), Point2D(1, 3), Point2D(-1, 3)
        )
        val edges = vertices.zipWithNext() + (vertices.last() to vertices.first())
        val fromEdges = PolygonMatrix(edges).apply { fillPolygonSect() }
        val fromPoints = PolygonMatrix(emptyList()).apply { fillPolygonPoints(vertices, Point2D(2, 2)) }

        for (matrix in listOf(fromEdges, fromPoints)) {
            assertEquals(1L, matrix.get(0, 0))
            assertEquals(1L, matrix.get(1, 2))
            assertEquals(1L, matrix.get(-1, -1))
            assertEquals(0L, matrix.get(2, 2))
            assertEquals(List(5) { 1L }, matrix.getRaw(-1))
            assertEquals(List(5) { 1L }, matrix.copy().getCol(-1))
        }
    }

    @Test
    fun rearrangementIgnoresEmptyParts() {
        val rearrangement = Rearrangement(listOf("", "a", "aa").map { it.toStringData() })
        assertEquals(3L, rearrangement.count("aaa".toStringData()))
        assertFalse(rearrangement.canComposite("b".toStringData()))
    }

    @Test
    fun cycleSearchUsesCustomEdgesAndReturnsOnlyClosedPaths() {
        val graph = object : SimpleGraph<Int>() {
            override fun next(node: Int): List<Int> = emptyList()
        }
        val edges = mapOf(0 to listOf(1, 9), 1 to listOf(2), 2 to listOf(3), 3 to listOf(0))
        val cycles = graph.searchLoop(0, EmptyGraphData) { current ->
            edges[current.node].orEmpty().map { NodesWithData(current.node, it, EmptyGraphData) }
        }

        assertEquals(listOf(listOf(0 to 1, 1 to 2, 2 to 3, 3 to 0)), cycles)
        assertTrue(graph.searchLoop(0, EmptyGraphData).isEmpty())
    }
}
