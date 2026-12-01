package com.example.aoc26.util

import java.lang.Math.sqrt

/**
 * @author Тамара Синева on 11.12.2023
 */
fun gcd(_a: Long, _b: Long): Long {
    // Отрицательное представление позволяет обработать Long.MIN_VALUE.
    var a = if (_a > 0) -_a else _a
    var b = if (_b > 0) -_b else _b
    while (b != 0L) {
        val remainder = a % b
        a = b
        b = remainder
    }
    return Math.negateExact(a)
}

inline fun gcd(a: Int, b: Int): Int = Math.toIntExact(gcd(a.toLong(), b.toLong()))

fun lcm(a: Long, b: Long): Long {
    if (a == 0L || b == 0L) return 0L
    val product = Math.multiplyExact(a / gcd(a, b), b)
    return if (product < 0) Math.negateExact(product) else product
}

inline fun lcm(a: Int, b: Int): Long = lcm(a.toLong(), b.toLong())

fun squareEx(a: Double, b: Double, c: Double): List<Double> {
    if (a == 0.0) return listOf(-c / b)
    val d = (b * b) - (4 * a * c)
    if (d < 0) return emptyList()
    if (d == 0.0) return listOf(-b / (2 * a))
    else return listOf((-b + sqrt(d)) / (2 * a), (-b - sqrt(d)) / (2 * a))
}

fun Int.toArr(): ByteArray = ByteArray(300).also { arr -> arr[this] = 1 }

fun Int.inArr(b: ByteArray): Boolean = b[this].toInt() == 1

fun Int.addToArr(b: ByteArray):ByteArray = b.also { arr-> arr[this] = 1 }


