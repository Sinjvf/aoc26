package com.example.solutions

import com.example.ILogger
import com.microsoft.z3.Context

class DaySolution7(private val logger: ILogger) : DaySolution {
    override val part1 = object : DaySolutionPart {
        private var longRes: Long = 0L
        private val map = mutableMapOf<String, Point>()

        override fun handleLine(inputStr: String, pos: Int) {
            fillMap(inputStr, map)
        }

        override fun obtainResult(): String {
            val coord = getCoord("SHOVEL", map)
            return "${coord.x},${coord.y}"
        }


    }
    override val part2 = object : DaySolutionPart {
        private var longRes: Long = 0L
        val context = Context()
        val solver = context.mkSolver()


        override fun handleLine(inputStr: String, pos: Int) {
            fillMapZ3(inputStr)
        }

        override fun obtainResult(): String {
            print(solver.check())
            val x = solver.model.eval(x("X"), true)

            val y = solver.model.eval(y("X"), true)
            return "$x,$y"
        }


        fun x(name: String) = context.mkRealConst("${name}_x")
        fun y(name: String) = context.mkRealConst("${name}_y")

        fun real(x:Int) = context.mkReal(x)

        fun dirX(name: String, x: Int) = context.mkAdd(real(x), x(name))
        fun dirY(name: String, y: Int) = context.mkAdd(real(y), y(name))

        fun sumX(p1: String, p2: String) = context.mkAdd(x(p1), x(p2))
        fun sumY(p1: String, p2: String) = context.mkAdd(y(p1), y(p2))


        fun fillMapZ3(inputStr: String) {
            val pointN = inputStr.split(" is ")
            when {
                pointN[1].contains("at") -> {
                    val coor = pointN[1].drop(3).split(",").map { it.trimIndent().toInt() }

                    solver.add(context.mkEq(x(pointN[0]), real(coor[0])))
                    solver.add(context.mkEq(y(pointN[0]), real(coor[1])))
                }

                pointN[1].contains(" from ") -> {
                    val split1 = pointN[1].split(" from ")
                    val coor = split1[0].split(",").map { it.trimIndent().toInt() }

                    solver.add(context.mkEq(x(pointN[0]), dirX(split1[1], coor[0])))
                    solver.add(context.mkEq(y(pointN[0]), dirY(split1[1], coor[1])))
                }

                pointN[1].contains("between") -> {
                    val names = pointN[1].drop(8).split(" and ")


                    solver.add(
                        context.mkEq(
                            context.mkMul(x(pointN[0]), real(2)),
                            sumX(names[0], names[1])
                        )
                    )

                    solver.add(
                        context.mkEq(
                            context.mkMul(y(pointN[0]), real(2)),
                            sumY(names[0], names[1])
                        )
                    )
                }
            }
        }
    }
}


private fun fillMap(inputStr: String, map: MutableMap<String, Point>) {
    val pointN = inputStr.split(" is ")
    when {
        pointN[1].contains("at") -> {
            val coor = pointN[1].drop(3).split(",").map { it.trimIndent().toInt() }
            map[pointN[0]] = Point2D(coor[0], coor[1])

            // println("${pointN[0]}  Point (${coor[0]}, ${coor[1]})" )
        }

        pointN[1].contains(" from ") -> {
            val split1 = pointN[1].split(" from ")
            val coor = split1[0].split(",").map { it.trimIndent().toInt() }
            map[pointN[0]] = Direction(PointName(split1[1]), coor[0], coor[1])

            //      println("${pointN[0]}  Direction (${split1[1]}, ${coor[0]}, ${coor[1]})" )
        }

        pointN[1].contains("between") -> {
            val names = pointN[1].drop(8).split(" and ")
            map[pointN[0]] = Betw(PointName(names[0]), PointName(names[1]))

            //    println("${pointN[0]}  between (${names[0]}, ${names[1]})" )
        }
    }
}

private fun getCoord(name: String, map: MutableMap<String, Point>): Point2D {

    val point = map[name]!!
    //    println("getCoord $name")

    return when (point) {
        is Point2D -> point
        is PointName -> getCoord(point.name, map)
        is Direction -> {
            val base = getCoord(point.point.name, map)
            map[point.point.name] = base
            //       println("  ${point.point.name} -> $base")
            Point2D(base.x + point.x, base.y + point.y)
        }

        is Betw -> {
            val p1 = getCoord(point.p1.name, map)
            map[point.p1.name] = p1
            //       println("  ${point.p1.name} -> $p1")
            val p2 = getCoord(point.p2.name, map)
            map[point.p2.name] = p2
            //          println("${point.p2.name} -> $p2")
            Point2D((p1.x + p2.x) / 2, (p1.y + p2.y) / 2)
        }

        is Comp -> throw IllegalArgumentException()
    }
}
/*
private fun fillMap2(inputStr: String, map: MutableMap<String, MutableSet<Point>>) {
    val pointN = inputStr.split(" is ")
    when {
        pointN[1].contains("at") -> {
            val coor = pointN[1].drop(3).split(",").map { it.trimIndent().toInt() }
            map.getOrPut(pointN[0], { mutableSetOf<Point>() })
            map[pointN[0]]!!.add(Point2D(coor[0], coor[1]))
            // println("${pointN[0]}  Point (${coor[0]}, ${coor[1]})" )
        }

        pointN[1].contains(" from ") -> {
            val split1 = pointN[1].split(" from ")
            val coor = split1[0].split(",").map { it.trimIndent().toInt() }
            map.getOrPut(pointN[0], { mutableSetOf<Point>() })
            map[pointN[0]]!!.add(Direction(PointName(split1[1]), coor[0], coor[1]))

            map.getOrPut(split1[1], { mutableSetOf<Point>() })
                .add(Direction(PointName(pointN[0]), -coor[0], -coor[1]))


            //      println("${pointN[0]}  Direction (${split1[1]}, ${coor[0]}, ${coor[1]})" )
        }

        pointN[1].contains("between") -> {
            val names = pointN[1].drop(8).split(" and ")
            map.getOrPut(pointN[0], { mutableSetOf<Point>() })
            map[pointN[0]]!!.add(Betw(PointName(names[0]), PointName(names[1])))


            map.getOrPut(names[0], { mutableSetOf<Point>() })
                .add(Comp(PointName(pointN[0]), PointName(names[1])))

            map.getOrPut(names[1], { mutableSetOf<Point>() })
                .add(Comp(PointName(pointN[0]), PointName(names[0])))
            //    println("${pointN[0]}  between (${names[0]}, ${names[1]})" )
        }
    }
}

private fun singleCh(name: String, map: MutableMap<String, MutableSet<Point>>): Boolean {

    val point = map[name]!!
    //    println("getCoord $name")
    var ch = false
    when {
        point.any { it is Point2D } -> {
            val coord = point.filterIsInstance<Point2D>().firstOrNull()!!
            point.filterIsInstance<PointName>().forEach {
                if (map[it.name]?.any { it is Point2D } != true) {
                    map.getOrPut(it.name, { mutableSetOf() }).add(coord)
                    ch = true
                    //          println("${it.name}, ")
                }
            }
            point.filterIsInstance<Direction>().forEach {
                if (map[it.point.name]?.any { it is Point2D } != true) {
                    map.getOrPut(it.point.name, { mutableSetOf() })
                        .add(Point2D(coord.x - it.x, coord.y - it.y))
                    //          println(" ${it.point.name}, ")
                    ch = true
                }
            }
            point.filterIsInstance<Betw>().forEach {
                if (map[it.p1.name]?.any { it is Point2D } == true && map[it.p2.name]?.any { it is Point2D } != true) {
                    val p1C = map[it.p1.name]!!.filterIsInstance<Point2D>().firstOrNull()!!
                    map.getOrPut(it.p2.name, { mutableSetOf() })
                        .add(Point2D(coord.x * 2 - p1C.x, coord.y * 2 - p1C.y))
                    //         print(" ${it.p2.name}, ")
                    ch = true
                }
                if (map[it.p2.name]?.any { it is Point2D } == true && map[it.p1.name]?.any { it is Point2D } != true) {
                    val p2C = map[it.p2.name]!!.filterIsInstance<Point2D>().firstOrNull()!!
                    map.getOrPut(it.p1.name, { mutableSetOf() })
                        .add(Point2D(coord.x * 2 - p2C.x, coord.y * 2 - p2C.y))
                    //        print("${it.p1.name}, ")
                    ch = true
                }
            }
            point.filterIsInstance<Comp>().forEach {
                if (map[it.p1.name]?.any { it is Point2D } == true && map[it.p2.name]?.any { it is Point2D } != true) {
                    val p1C = map[it.p1.name]!!.filterIsInstance<Point2D>().firstOrNull()!!
                    map.getOrPut(it.p2.name, { mutableSetOf() })
                        .add(Point2D(coord.x * 2 - p1C.x, coord.y * 2 - p1C.y))
                    //       print("${it.p2.name}, ")
                    ch = true
                }
                if (map[it.p2.name]?.any { it is Point2D } == true && map[it.p1.name]?.any { it is Point2D } != true) {
                    val p2C = map[it.p2.name]!!.filterIsInstance<Point2D>().firstOrNull()!!
                    map.getOrPut(it.p1.name, { mutableSetOf() })
                        .add(Point2D((coord.x + p2C.x) / 2, (coord.y + p2C.y) / 2))
                    //      print("${it.p1.name}, ")
                    ch = true
                }
            }
        }

        point.any { it is PointName } -> {
            val names = point.filterIsInstance<PointName>().map { it.name }
            val instr = map.filter { names.contains(it.key) }.flatMap { it.value }
            if (instr.any { it is Point2D }) {
                val p = instr.first { it is Point2D }
                names.forEach {
                    map.getOrPut(it, { mutableSetOf() }).add(p)
                }
                return true
            }
        }

        point.any { it is Direction } -> {
            point.filterIsInstance<Direction>().forEach { cPoint ->

                val base = map[cPoint.point.name]
                val p = base?.filterIsInstance<Point2D>()?.firstOrNull()

                if (p != null) {
                    map.getOrPut(name, { mutableSetOf() })
                        .add(Point2D(p.x + cPoint.x, p.y + cPoint.y))
                    return true
                }
            }
        }

        point.any { it is Betw } -> {
            val points = point.filterIsInstance<Betw>()

            val list = points.toList()
            for (i in point.indices) {
                for (j in i + 1..<list.size) {
                    if (list[i].p1.name == list[j].p1.name) {
                        if (list[i].p2.name != list[j].p2.name) {
                            map.getOrPut(list[i].p2.name, { mutableSetOf() })
                                .add(PointName(list[j].p2.name))
                            map.getOrPut(list[j].p2.name, { mutableSetOf() })
                                .add(PointName(list[i].p2.name))
                        }
                    }


                    if (list[i].p2.name == list[j].p2.name) {
                        if (list[i].p1.name != list[j].p1.name) {
                            map.getOrPut(list[i].p1.name, { mutableSetOf() })
                                .add(PointName(list[j].p1.name))

                            map.getOrPut(list[j].p1.name, { mutableSetOf() })
                                .add(PointName(list[i].p1.name))
                        }
                    }
                }
            }
            points.forEach { cPoint ->

                val p1 = map[cPoint.p1.name]?.filterIsInstance<Point2D>()?.firstOrNull()
                val p2 = map[cPoint.p2.name]?.filterIsInstance<Point2D>()?.firstOrNull()
                if (p1 != null && p2 != null) {
                    map.getOrPut(name, { mutableSetOf() })
                        .add(Point2D((p1.x + p2.x) / 2, (p1.y + p2.y) / 2))
                    return true
                }
            }
        }

        point.any { it is Comp } -> {
            val points = point.filterIsInstance<Comp>()
            val list = points.toList()
            for (i in point.indices) {
                for (j in i + 1..<list.size) {
                    if (list[i].p1.name == list[j].p1.name) {
                        if (list[i].p2.name != list[j].p2.name) {
                            map.getOrPut(list[i].p2.name, { mutableSetOf() })
                                .add(PointName(list[j].p2.name))
                            map.getOrPut(list[j].p2.name, { mutableSetOf() })
                                .add(PointName(list[i].p2.name))
                        }
                    }

                    if (list[i].p2.name == list[j].p2.name) {
                        if (list[i].p1.name != list[j].p1.name) {
                            map.getOrPut(list[i].p1.name, { mutableSetOf() })
                                .add(PointName(list[j].p1.name))
                            map.getOrPut(list[j].p1.name, { mutableSetOf() })
                                .add(PointName(list[i].p1.name))
                        }
                    }
                }
            }
            point.filterIsInstance<Comp>().forEach { cPoint ->

                val p1 = map[cPoint.p1.name]?.filterIsInstance<Point2D>()?.firstOrNull()
                val p2 = map[cPoint.p2.name]?.filterIsInstance<Point2D>()?.firstOrNull()
                if (p1 != null && p2 != null) {
                    map.getOrPut(name, { mutableSetOf() })
                        .add(Point2D((2 * p1.x - p2.x), (p1.y * 2 - p2.y)))
                    return true
                }
            }
        }


    }
    return ch
}



private fun getCoord2(name: String, map: MutableMap<String, MutableSet<Point>>): Point2D {

    val point = map[name]!!
    //    println("getCoord $name")

    when {
        point.any { it is Point2D } -> return point.filterIsInstance<Point2D>().firstOrNull()!!
        point.any { it is PointName } -> {
            val name = point.filterIsInstance<PointName>().firstOrNull()!!

            val coord = getCoord2(name.name, map)
            map.getOrPut(name.name, { mutableSetOf() }).add(coord)
            return coord
        }

        point.any { it is Direction } -> {

            val dir = point.filterIsInstance<Direction>().firstOrNull()!!
            val base = getCoord2(dir.point.name, map)

            map.getOrPut(dir.point.name, { mutableSetOf() }).add(base)
            return Point2D(base.x + dir.x, base.y + dir.y)

        }

        point.any { it is Betw } -> {
            val betw = point.filterIsInstance<Betw>().firstOrNull()!!

            val p1 = getCoord2(betw.p1.name, map)
            map.getOrPut(betw.p1.name, { mutableSetOf() }).add(p1)
            val p2 = getCoord2(betw.p2.name, map)
            map.getOrPut(betw.p1.name, { mutableSetOf() }).add(p2)

            return Point2D((p1.x + p2.x) / 2, (p1.y + p2.y) / 2)

        }

        point.any { it is Comp } -> {
            val comp = point.filterIsInstance<Comp>().firstOrNull()!!

            val p1 = getCoord2(comp.p1.name, map)
            map.getOrPut(comp.p1.name, { mutableSetOf() }).add(p1)
            val p2 = getCoord2(comp.p2.name, map)
            map.getOrPut(comp.p1.name, { mutableSetOf() }).add(p2)

            return Point2D((p1.x * 2 - p2.x), (p1.y * 2 - p2.y))

        }
    }
    throw IllegalArgumentException()
}*/

/* fun getCoord(name: String): Point2D{
       val point = map[name]!!
       if (point is Point2D) return point

       val stack = ArrayDeque<Point>()
       stack.add(point)

       while (stack.isNotEmpty()) {
           val curr = stack.removeLast()

           when{
               (curr is Point2D) ->continue
               curr is Direction ->{
                   val base = curr.point
                   when {
                       base is Point2D-> map[curr] =
                   }
               }
           }

       }
   }*/
private sealed class Point()
private data class Point2D(val x: Int, val y: Int) : Point() {
    override fun toString(): String {
        return "($x, $y)"
    }
}

private data class PointName(val name: String) : Point() {
    override fun toString(): String {
        return "$name"
    }
}

private sealed interface Instr
private data class Direction(val point: PointName, val x: Int, val y: Int) : Point(), Instr {
    override fun toString(): String {
        return "${point.name} ->"
    }
}

private data class Betw(val p1: PointName, val p2: PointName) : Point(), Instr {
    override fun toString(): String {
        return "${p1.name}..${p2.name}"
    }
}

private data class Comp(val p1: PointName, val p2: PointName) : Point(), Instr {
    override fun toString(): String {
        return "${p1.name} - ${p2.name}"
    }
}


