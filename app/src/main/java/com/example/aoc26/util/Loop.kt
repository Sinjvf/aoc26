package com.example.aoc26.util

/**
 *
 *
 * @author Тамара Синева on 20.12.2023
 */

/*пока только для больших циклов*/
fun <T : CountedLoopRes> findSum(
    empty: T,
    compute: () -> T,
    n: Int
): T {

    require(n >= 0)
    val data = findLoopSize(compute, n)
    if (data.begin == -1) {
        /*цикл не найден*/
        return (0 until n).map {
            data.map[it]!!
        }.let {
            if (it.isEmpty()) empty
            else it.reduce { prev, next -> prev.plus(next) as T }
        }
    }
    val sumBeforeLoop = (0 until data.begin).map {
        data.map[it]!!
    }.let {
        if (it.isEmpty()) empty
        else it.reduce { prev, next -> prev.plus(next) as T }
    }
    val sumInLoop = (data.begin..(data.begin + data.size - 1)).map {
        data.map[it]!!
    }.let {
        if (it.isEmpty()) empty
        else it.reduce { prev, next -> prev.plus(next) as T }
    }
    val sumInLastLoop = (0..data.findNLoopPosition(n.toLong())).map {
        data.map[data.begin + it]!!
    }.let {
        if (it.isEmpty()) empty
        else it.reduce { prev, next -> prev.plus(next) as T }
    }

    return sumBeforeLoop.plus(sumInLoop.mult(data.findFullLoopCount(n.toLong()))).plus(sumInLastLoop) as T
}

/** Ищет два одинаковых блока в пределах первых [max] значений. */
fun <T : LoopRes> findLoopSize(
    compute: () -> T,
    max: Int = Int.MAX_VALUE
): LoopData<T> {
    require(max >= 0)
    val values = mutableListOf<Int>()
    val results = mutableMapOf<Int, T>()
    val positions = mutableMapOf<Int, MutableSet<Int>>()
    for (index in 0 until max) {
        val result = compute()
        val value = result.getInt()
        values.add(value)
        results[index] = result

        val matchingPositions = positions.getOrPut(value) { mutableSetOf() }
        for (middle in matchingPositions) {
            val period = index - middle
            val start = middle - period
            if (start !in matchingPositions) continue
            if ((0 until period).all { offset -> values[start + offset] == values[middle + offset] }) {
                return LoopData(start, period, results)
            }
        }
        matchingPositions.add(index)
    }
    return LoopData(-1, -1, results)
}

class LoopData<T : LoopRes>(
    val begin: Int,
    val size: Int,
    val map: Map<Int, T>
) {
    fun findNLoopRes(n: Long): T {
        val position = findNLoopPosition(n)
        return map[begin + position]!!
    }
    fun findNLoopPosition(n: Long): Int = ((n - 1 - begin) % size).toInt()

    fun findFullLoopCount(n:Long):Int = ((n - 1 - begin) / size).toInt()

}

interface LoopRes {
    fun getInt(): Int
}

interface CountedLoopRes : LoopRes {
    fun plus(a: CountedLoopRes): CountedLoopRes
    fun mult(a: Int): CountedLoopRes
}