package com.example.aoc26.util

import java.util.LinkedList

// старые методы, не факт, что сработают


fun <Node, Data : GraphData> Graph<Node, Data>.searchLoop(
    startNode: Node,
    startData: Data,
    nextF: ((data: NodesWithData<Node, Data>) -> List<NodesWithData<Node, Data>>)? = null
): List<List<Pair<Node, Node>>> {

    val cycles = mutableListOf<List<Pair<Node, Node>>>()
    val path = mutableListOf<Pair<Node, Node>>()
    val visited = mutableSetOf(startNode)

    fun visit(current: NodesWithData<Node, Data>) {
        val neighbors = nextF?.invoke(current) ?: next(current)
        for (neighbor in neighbors) {
            val edge = current.node to neighbor.node
            if (neighbor.node == startNode) {
                // При стандартном обходе проход туда и обратно по одному ребру не образует цикл.
                if (path.size != 1 || nextF != null) cycles.add(path + edge)
                continue
            }
            if (!visited.add(neighbor.node)) continue

            val accumulated = current.data.plus(neighbor.data) as Data
            path.add(edge)
            visit(NodesWithData(current.node, neighbor.node, accumulated))
            path.removeAt(path.lastIndex)
            visited.remove(neighbor.node)
        }
    }

    visit(NodesWithData(null, startNode, startData))
    return cycles
}

fun <Node, Data : GraphData> Graph<Node, Data>.findAll(
    startNode: Node,
    startData: Data,
    end: Node,
): List<SearchResult<Node, Data>> = buildList {
    val search1Res = search(
        startNode = startNode,
        startData = startData,
        isFinish = { nodesWithData -> nodesWithData.node == end },
    )
    val search1 = search1Res.reversedPathTo(end)
    val cost = search1?.cost?.getLong() ?: return emptyList()

    val path = search1.path
    add(search1Res)

    //  println("findAll path = $path")
    path.forEach {
        addAll(findAnother(startNode, startData, end, search1.cost.getLong(), setOf(it)))
    }
}

fun <Node, Data : GraphData> Graph<Node, Data>.findAnother(
    startNode: Node,
    startData: Data,
    end: Node,
    cost: Long,
    exclude: Set<Node>
): List<SearchResult<Node, Data>> {
    if (exclude.contains(startNode) || exclude.contains(end)) return emptyList()

    val itSearchRes = search(
        startNode = startNode,
        startData = startData,
        isFinish = { nodesWithData -> nodesWithData.node == end },
        nextF = { nextExclude(it, exclude) }
    )
    val itSearch = itSearchRes.reversedPathTo(end)
    return buildList {
        //   println("findAnother exclude= $exclude  = $itSearch")
        if (itSearch?.cost?.getLong() == cost) {
            add(itSearchRes)
            /// println("findAnother exclude= $exclude  = $itSearchRes")
            itSearch.path.forEach {
                addAll(
                    findAnother(
                        startNode,
                        startData,
                        end,
                        cost,
                        buildSet { addAll(exclude);add(it) })
                )
            }
        }
    }
}

// возвращает "был ли он прерван"
fun <Node, Data : GraphData> Graph<Node, Data>.fullPath(
    startNode: Node,
    startData: Data,
    isFinish: (NodesWithData<Node, Data>) -> Boolean,
    onVisited: (NodesWithData<Node, Data>) -> Unit = { _ -> }
): Boolean {
    val queue =/* PriorityQueue(compareBy<Pair<Node, Data>> { it.second.getLong() })*/
        LinkedList<NodesWithData<Node, Data>>()
    queue.add(NodesWithData(null, startNode, startData))

    while (true) {
        val nodesWithData = queue.poll() ?: return false
        onVisited(nodesWithData)

        if (isFinish(nodesWithData)) return true

        next(nodesWithData)
            .forEach { newNData ->
                val newData = nodesWithData.data.plus(newNData.data) as Data
                queue.add(NodesWithData(nodesWithData.node, newNData.node, newData))
            }
    }
}
