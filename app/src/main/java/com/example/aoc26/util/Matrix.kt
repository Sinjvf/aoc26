package com.example.aoc26.util

import com.example.ILogger
import kotlin.collections.set

open class Matrix<T>() : Iterable<PositionData<T>> {
    protected val data = mutableMapOf<Point2D, T>()
    protected var xStart = 0
    protected var yStart = 0

    private val columns: IntRange get() = coordinateRange(xStart, xSize)
    private val rows: IntRange get() = coordinateRange(yStart, ySize)

    private fun coordinateRange(start: Int, size: Int): IntRange =
        if (size == 0) IntRange.EMPTY else start..Math.toIntExact(start.toLong() + size - 1)

    fun copy(): Matrix<T> {
        val newM = Matrix<T>()
        newM.data.putAll(data)
        newM.xStart = xStart
        newM.yStart = yStart
        newM.ySize = ySize
        newM.xSize = xSize
        return newM
    }

    constructor(x: Int, y: Int, space: T) : this() {
        for (i in 0 until x) {
            for (j in 0 until y) {
                data.put(Point2D(i, j), space)
            }
        }
        xSize = x
        ySize = y
    }

    constructor(x: Int, y: Int, space: (Point2D) -> T) : this() {
        for (i in 0 until x) {
            for (j in 0 until y) {
                data.put(Point2D(i, j), space(Point2D(i, j)))

            }
        }
        xSize = x
        ySize = y
    }
    constructor( data : Map<Point2D, T>, sizeX: Int, sizeY: Int) : this() {
        this.data.putAll(data)
        xSize = sizeX
        ySize = sizeY
    }


    fun addRaw(y: Int, nodes: Collection<T>) {
        if (xSize == 0) {
            xSize = nodes.size
        } else {
            if (xSize != nodes.size) throw IllegalArgumentException("bad raw size. Expected $xSize got ${nodes.size}")
        }
        ySize = maxOf(ySize, y - yStart + 1)

        nodes.forEachIndexed { index, t -> data.put(Point2D(xStart + index, y), t) }

    }

    fun addColumn(x: Int, nodes: Collection<T>) {
        if (ySize == 0) {
            ySize = nodes.size
        } else {
            if (ySize != nodes.size) throw IllegalArgumentException("bad column size. Expected $ySize got ${nodes.size}")
        }
        xSize = maxOf(xSize, x - xStart + 1)
        nodes.forEachIndexed { index, t -> data.put(Point2D(x, yStart + index), t) }
    }

    fun get(point: Point2D): T {
        if (!pointInRange(point)) throw IllegalArgumentException("bad point $point")
        return data.get(point) ?: throw IllegalArgumentException("empty data $point")
    }

    fun get(x: Int, y: Int): T {
        val point = Point2D(x, y)
        if (!pointInRange(point)) throw IllegalArgumentException("bad point $point")
        return data.get(point) ?: throw IllegalArgumentException("empty data $point")
    }

    fun getOrNull(x: Int, y: Int): T? {
        try {

            val point = Point2D(x, y)
            if (!pointInRange(point)) throw IllegalArgumentException("bad point $point")
            return data.get(point) ?: throw IllegalArgumentException("empty data $point")
        } catch (e: IllegalArgumentException) {
            return null
        }
    }

    fun put(point: Point2D, node: T) {
        if (!pointInRange(point)) throw IllegalArgumentException("bad point $point")
        data.put(point, node)
    }

    fun add(point: Point2D, node: T) {
        data.put(point, node)
    }

    fun remove(point: Point2D) {
        if (!pointInRange(point)) throw IllegalArgumentException("bad point $point")
        data.remove(point)
    }

    fun put(x: Int, y: Int, node: T) {
        val point = Point2D(x, y)
        if (!pointInRange(point)) throw IllegalArgumentException("bad point $point")
        data.put(point, node)
    }

    fun pointInRange(point: Point2D): Boolean =
        data.get(point) != null

    override fun iterator(): Iterator<PositionData<T>> = iterator {
        data.forEach {
            yield(PositionData(it.key, it.value))
        }
    }

    var ySize: Int = 0
    var xSize: Int = 0

    fun print(
        logger: ILogger?,
        separator: String = "",
        printString: ((T, Point2D) -> String)? = null
    ) {
        for (y in rows) {
            val builder = StringBuilder()
            for (x in columns) {
                val point = Point2D(x, y)
                val pointS = data[point] ?: " "
                builder.append((printString?.invoke(get(point), point)) ?: pointS.toString())
                    .append(separator)
            }
            logger?.logD(builder.toString()) ?: println(builder.toString())
        }
    }

    fun getCol(x: Int): List<T> = buildList {
        for (i in rows) {
            add(get(Point2D(x, i)))
        }
    }

    fun getRaw(y: Int): List<T> = buildList {
        for (i in columns) {
            add(get(Point2D(i, y)))
        }
    }

    fun clear() {
        data.clear()
    }

    fun onEachDiagonal(action: (List<T>) -> Unit) {
        if (xSize == 0 || ySize == 0) return

        for (verticalStep in listOf(1, -1)) {
            val firstRow = if (verticalStep == 1) rows.first else rows.last
            for (offset in 0..(xSize + ySize - 2)) {
                val firstColumn = maxOf(0, offset - (ySize - 1))
                val lastColumn = minOf(xSize - 1, offset)
                val diagonal = buildList {
                    for (column in firstColumn..lastColumn) {
                        val point =
                            Point2D(xStart + column, firstRow + verticalStep * (offset - column))
                        if (pointInRange(point)) add(get(point))
                    }
                }
                if (diagonal.isNotEmpty()) action(diagonal)
            }
        }
    }

    fun getNei(pos: Point2D): List<Point2D> = buildList {
        if (pos.y > rows.first) {
            if (pos.x > columns.first) {
                add(Point2D(pos.x - 1, pos.y - 1))
            }
            add(Point2D(pos.x, pos.y - 1))
            if (pos.x < columns.last) {
                add(Point2D(pos.x + 1, pos.y - 1))
            }
        }
        if (pos.x > columns.first) {
            add(Point2D(pos.x - 1, pos.y))
        }
        if (pos.x < columns.last) {
            add(Point2D(pos.x + 1, pos.y))
        }
        if (pos.y < rows.last) {
            if (pos.x > columns.first) {
                add(Point2D(pos.x - 1, pos.y + 1))
            }
            add(Point2D(pos.x, pos.y + 1))
            if (pos.x < columns.last) {
                add(Point2D(pos.x + 1, pos.y + 1))
            }
        }
    }

    fun horizontalReflection(){
        for (i in 0..xSize/2){
            for (j in 0..<ySize){
                val ch = data[Point2D(i, j)]!!
                data[Point2D(i, j)] = data[Point2D(xSize- i-1, j)]!!
                data[Point2D(xSize- i-1, j)] = ch
            }
        }
    }
    fun horizontalReflectionCopy(): Matrix<T>{
        val cData = this.copy()
        for (i in 0..xSize/2){
            for (j in 0..<ySize){
                val ch = cData.data[Point2D(i, j)]!!
                cData.data[Point2D(i, j)] = cData.data[Point2D(xSize- i-1, j)]!!
                cData.data[Point2D(xSize- i-1, j)] = ch
            }
        }
        return cData
    }

    fun verticalReflection(){
        for (i in 0..<xSize){
            for (j in 0..ySize/2){
                val ch = data[Point2D(i, j)]!!
                data[Point2D(i, j)] = data[Point2D(i, ySize - j-1)]!!
                data[Point2D(i, ySize-j-1)] = ch
            }
        }
    }
    fun verticalReflectionCopy(): Matrix<T>{
        val cData = this.copy()
        for (i in 0..<xSize){
            for (j in 0..ySize/2){
                val ch = cData.data[Point2D(i, j)]!!
                cData.data[Point2D(i, j)] = cData.data[Point2D(i, ySize - j-1)]!!
                cData.data[Point2D(i, ySize-j-1)] = ch
            }
        }
        return cData
    }

    fun switchIJ(){
        for (i in 0..<xSize){
            for (j in 0..<ySize){
                val ch = data[Point2D(i, j)]!!
                data[Point2D(i, j)] = data[Point2D(j, i)]!!
                data[Point2D(j, i)] = ch
            }
        }
    }

    fun switchIJCopy(): Matrix<T>{
        val cData = this.copy()
        for (i in 0..<xSize){
            for (j in 0..<ySize){
                val ch = cData.data[Point2D(i, j)]!!
                cData.data[Point2D(i, j)] = cData.data[Point2D(j, i)]!!
                cData.data[Point2D(j, i)] = ch
            }
        }
        return cData
    }
}


data class PositionData<T>(val pos: Point2D, val data: T)