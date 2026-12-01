package com.example.aoc26.util


/**
 * бинарный поиск по сортированному списку.
 * start, end - начальный и конечный индексы поиска и результат поиска
 *
 * возвращает индекс найденного элемента
 * либо -1 если искомый не найден
 * */
fun binarySearch(
    start: Pair<Int, SearchResultType>,
    end: Pair<Int, SearchResultType>,
    compute: (Int) -> SearchResultType
): Int {
    var low = start.first.toLong()
    var high = end.first.toLong()
    var candidate = -1
    while (low <= high) {
        val middle = low + (high - low) / 2
        val index = middle.toInt()
        val result = when (index) {
            start.first -> if (start.first == end.first) compute(index) else start.second
            end.first -> end.second
            else -> compute(index)
        }
        when (result) {
            SearchResultType.EQUAL -> return index
            SearchResultType.LESS -> low = middle + 1
            SearchResultType.MORE -> high = middle - 1
            SearchResultType.LESS_OR_EQUAL -> {
                candidate = index
                low = middle + 1
            }
            SearchResultType.MORE_OR_EQUAL -> {
                candidate = index
                high = middle - 1
            }
        }
    }
    return candidate
}

enum class SearchResultType {
    LESS,
    MORE,
    EQUAL,
    LESS_OR_EQUAL,
    MORE_OR_EQUAL
}