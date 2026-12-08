package com.example.solutions

import com.example.ILogger
import com.example.aoc26.util.Matrix
import com.example.aoc26.util.Point2D

class DaySolution6(
    private val logger: ILogger,
    private val anchorPositions: Map<Int, Point2D> = mapOf(
        1 to Point2D(47, 30),
        2 to Point2D(29, 59),
        3 to Point2D(56, 35),
    ),
    private val targetLightId: Int = 2026,
) : DaySolution {
    override val part1 = object : DaySolutionPart {
        private var longRes: Long = 0L
        private val map = mutableMapOf<Int, MutableSet<Int>>()
        val data = mutableMapOf<Point2D, Int>()

        override fun handleLine(inputStr: String, pos: Int) {

            val split = inputStr.split('-')
            val first = split[0].toInt()
            val split2 = split[1].split(',').map { it.toInt() }
            map.getOrPut(first, { mutableSetOf<Int>() })
            map[first]?.addAll(split2.toSet())

            for (i in split2.indices) {
                map.getOrPut(split2[i], { mutableSetOf<Int>() })
                map[split2[i]]?.add(first)
            }
        }

        override fun obtainResult(): String {
            val size = fill(data, map)
            longRes = data.get(Point2D(size / 2, size / 2))!!.toLong()
            return longRes.toString()
        }
    }


    override val part2 = object : DaySolutionPart {
        private var longRes: Long = 0L
        private val map = mutableMapOf<Int, MutableSet<Int>>()
        val data = mutableMapOf<Point2D, Int>()
        val anchors = mutableMapOf<Int, Point2D>()

        override fun handleLine(inputStr: String, pos: Int) {
            val split = inputStr.split('-')
            val first = split[0].toInt()
            val split2 = split[1].split(',').map { it.toInt() }
            map.getOrPut(first, { mutableSetOf<Int>() })
            map[first]?.addAll(split2.toSet())

            for (i in split2.indices) {
                map.getOrPut(split2[i], { mutableSetOf<Int>() })
                map[split2[i]]?.add(first)
            }
        }

        override fun obtainResult(): String {


            val act: (Int, Point2D) -> Unit = { it, poit ->
                when (it) {
                    1 -> anchors[1] = poit
                    2 -> anchors[2] = poit
                    3 -> anchors[3] = poit
                    targetLightId -> anchors[targetLightId] = poit
                }
            }
            val size = fill(data, map)
            val matrix = Matrix(data, size, size)

            data.forEach { act(it.value, it.key) }


            println(anchorPositions)
            println(anchors)


            val new = find(anchors, size)!!

            matrix.print(logger, ",")
            println(anchorPositions)
            println(new)
            val xShift = anchorPositions[1]!!.x - new[1]!!.x
            val yShift = anchorPositions[1]!!.y - new[1]!!.y


            println("$xShift, $yShift")

            return "${new[targetLightId]!!.x + xShift},${new[targetLightId]!!.y + yShift}"
        }

        fun signX(map: Map<Int, Point2D>, key1: Int, key2: Int) =
            map[key1]!!.x.compareTo(map[key2]!!.x)

        fun signY(map: Map<Int, Point2D>, key1: Int, key2: Int) =
            map[key1]!!.y.compareTo(map[key2]!!.y)

        fun checkAnchX(anchors: Map<Int, Point2D>, key1: Int, key2: Int) =
            signX(anchorPositions, key1, key2) == signX(anchors, key1, key2)

        fun checkAnchY(anchors: Map<Int, Point2D>, key1: Int, key2: Int) =
            signY(anchorPositions, key1, key2) == signY(anchors, key1, key2)

        fun checkAllX(anchors: Map<Int, Point2D>) =
            checkAnchX(anchors, 1, 2) && checkAnchX(anchors, 1, 3) && checkAnchX(anchors, 2, 3)

        fun checkAllY(anchors: Map<Int, Point2D>) =
            checkAnchY(anchors, 1, 2) && checkAnchY(anchors, 1, 3) && checkAnchY(anchors, 2, 3)

        fun checkAll(anchors: Map<Int, Point2D>) = checkAllX(anchors) && checkAllY(anchors)


        fun findAncHV(anchors: Map<Int, Point2D>, size: Int):  Map<Int, Point2D>? {
            if (checkAll(anchors)) return anchors
            val aH = anchorsX(anchors, size)
            if (checkAll(aH)) return aH
            else {
                val aHV = anchorsY(aH, size)
                if (checkAll(aHV)) return aHV
            }

            val aV = anchorsY(anchors, size)
            if (checkAll(aV)) return  aV
            return null
        }

        fun find(anchors: Map<Int, Point2D>, size: Int):  Map<Int, Point2D>?{
            val ancHV = findAncHV(anchors, size)
            if (ancHV==null){
                val new = anchorsChIJ(anchors)
                return findAncHV(new, size)
            }
            return null

        }

        fun anchorsX(anchors: Map<Int, Point2D>, size: Int):  Map<Int, Point2D>  {
            val new = mutableMapOf<Int, Point2D>()
            anchors.keys.forEach {
                new[it] = Point2D(size - 1 - anchors[it]!!.x, anchors[it]!!.y)
            }
            return new
        }

        fun anchorsY(anchors: Map<Int, Point2D>, size: Int):  Map<Int, Point2D>  {
            val new = mutableMapOf<Int, Point2D>()
            anchors.keys.forEach {
                new[it] = Point2D(anchors[it]!!.x, size - 1 - anchors[it]!!.y)
            }
            return new
        }

        fun anchorsChIJ(anchors: Map<Int, Point2D>):  Map<Int, Point2D>  {
            val new = mutableMapOf<Int, Point2D>()
            anchors.keys.forEach {
                new[it] = Point2D(anchors[it]!!.y, anchors[it]!!.x)
            }
            return new
        }


    }
}

fun fill(data: MutableMap<Point2D, Int>, map: Map<Int, MutableSet<Int>>): Int {
    val versh = map.filter { it.value.size == 2 }.keys.toList()
    val first = versh.first()
    data[Point2D(0, 0)] = first
    var next = map[first]!!.first()
    var i = 1
    while (!versh.contains(next)) {

        data[Point2D(i, 0)] = next
        next = map[next]!!.first { map[it]!!.size <= 3 && it != data[Point2D(i - 1, 0)] }

        i++
    }
    data[Point2D(i, 0)] = next
    val size = data.size

    for (j in 1..<size) {
        for (i in 0..<size) {
            val next = getNext(data, map, i, j)
            data[Point2D(i, j)] = next
        }
    }
    return size
}

fun getNext(data: MutableMap<Point2D, Int>, map: Map<Int, MutableSet<Int>>, i: Int, j: Int): Int {

    val prev = data.get(Point2D(i, j - 1))
    val nexts = map[prev]
    var r = data.get(Point2D(i - 1, j - 1))
    if (r != null) {
        nexts?.remove(r)
    }
    r = data.get(Point2D(i + 1, j - 1))
    if (r != null) {
        nexts?.remove(r)
    }
    r = data.get(Point2D(i, j - 2))
    if (r != null) {
        nexts?.remove(r)
    }
    return nexts!!.first()
}