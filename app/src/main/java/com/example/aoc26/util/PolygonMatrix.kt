package com.example.aoc26.util

class PolygonMatrix(list: List<Pair<Point2D, Point2D>>) : Matrix<Long>() {

    private val sections = list.map { (first, last) -> first.copy() to last.copy() }
    private data class VerticalEdge(val x: Int, val lowerY: Int, val upperY: Int)

    /**
     * Заполняет ограничивающий прямоугольник замкнутого ортогонального многоугольника.
     * Граница и внутренняя область получают значение 1, внешняя область — 0.
     */
    fun fillPolygonSect() {
        fill(sections)
    }

    /** Заполняет многоугольник по вершинам, включая указанную внешнюю точку в границы матрицы. */
    fun fillPolygonPoints(points: List<Point2D>, outPoint2D: Point2D) {
        val edges = points.zipWithNext() + listOfNotNull(
            points.lastOrNull()?.let { it to points.first() }
        )
        fill(edges, outPoint2D)
    }

    private fun fill(edges: List<Pair<Point2D, Point2D>>, outside: Point2D? = null) {
        val vertical = mutableListOf<VerticalEdge>()
        val horizontal = mutableMapOf<Int, MutableList<IntRange>>()
        for ((first, last) in edges) {
            if (first.x == last.x) {
                vertical.add(VerticalEdge(first.x, minOf(first.y, last.y), maxOf(first.y, last.y)))
            } else {
                require(first.y == last.y) { "Polygon edges must be horizontal or vertical" }
                horizontal.getOrPut(first.y) { mutableListOf() }
                    .add(minOf(first.x, last.x)..maxOf(first.x, last.x))
            }
        }

        val points = edges.flatMap { (first, last) -> listOf(first, last) } + listOfNotNull(outside)
        if (points.isEmpty()) {
            clear()
            xStart = 0
            yStart = 0
            xSize = 0
            ySize = 0
            return
        }

        val minX = points.minOf { it.x }
        val maxX = points.maxOf { it.x }
        val minY = points.minOf { it.y }
        val maxY = points.maxOf { it.y }
        val width = Math.toIntExact(maxX.toLong() - minX + 1)
        val height = Math.toIntExact(maxY.toLong() - minY + 1)

        clear()
        xStart = minX
        yStart = minY
        xSize = width
        ySize = height
        for (y in minY..maxY) {
            val verticalBorder = vertical.filter { y in it.lowerY..it.upperY }
            val borderXs = verticalBorder.mapTo(mutableSetOf()) { it.x }
            // Полуоткрытая граница исключает двойной учёт вершины при пересечении луча.
            val crossings = verticalBorder.filter { y < it.upperY }.map { it.x }.sorted()
            val horizontalBorder = horizontal[y].orEmpty()
            var crossingIndex = 0
            for (x in minX..maxX) {
                while (crossingIndex < crossings.size && crossings[crossingIndex] <= x) {
                    crossingIndex++
                }
                val inside = crossingIndex % 2 == 1
                val onBorder = x in borderXs || horizontalBorder.any { x in it }
                add(Point2D(x, y), if (inside || onBorder) 1L else 0L)
            }
        }
    }
}
