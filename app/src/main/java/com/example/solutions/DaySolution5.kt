package com.example.solutions

import com.example.ILogger

class DaySolution5(private val logger: ILogger) : DaySolution {
    override val part1 = object : DaySolutionPart {
        private var longRes: Long = 0L
        val act = mutableListOf<Action>()
        val set  = mutableSetOf<Int>()

        override fun handleLine(inputStr: String, pos: Int) {

            act.addAll(inputStr.split(" ").map { it.toAct() })

            for (i in act.indices){
                for (j in act.indices){
                    for(k in act.indices){
                        val next = act[k].act(act[j].act(act[i].act(0)))
                      //  println ("${act[i]}, ${act[j]}, ${act[k]}  = $next")
                        set.add(next)
                    }
                }
            }

         //   set.sorted().forEach { print("$it, ") }
            longRes = set.fold(0){res, next-> res+next}
        }

        override fun obtainResult(): String {
            return longRes.toString()
        }
    }
    override val part2 = object : DaySolutionPart {
        private var longRes: Long = 0L
        val act = mutableListOf<Action>()
        val set  = mutableSetOf<Int>()

        override fun handleLine(inputStr: String, pos: Int) {
            act.addAll(inputStr.split(" ").map { it.toAct() })
            stackCount()

            longRes = set.fold(0){res, next-> res+next}
        }
        override fun obtainResult(): String {
            return longRes.toString()
        }

        fun count(int:Int){
            if (int>=10000) return
            for (i in act.indices ){
                val next = act[i].act(int)
           //     print("(${act[i]}, $next), ")
                if(next<10000) {
                    set.add(act[i].act(int))
                    count(next)
                }
            }
        }

        fun stackCount(){
            val stack = ArrayDeque<Int>()
            stack.add(0)
            while (stack.isNotEmpty()) {
                val curr = stack.removeLastOrNull() ?: return
                for (i in act.indices) {

                    val next = act[i].act(curr)
               //     print("(${act[i]}, $next), ")
                    if(next<10000 && !set.contains(next)) {
                        set.add(next)
                        stack.add(next)
                    }
                }
            }
        }
    }
}


private fun String.toAct(): Action {
    val subStr = this.substring(1..this.length - 2)
    return when {
        subStr.startsWith("*") -> Mult(subStr.drop(1).toInt())
        subStr.startsWith("/") -> Des(subStr.drop(1).toInt())
        subStr.contains("->")->{
            val v = subStr.split("->")
            Ch(v.first(), v.last())
        }
        subStr == "oct" -> Oct()
        subStr == "bksp" -> Back()
        else -> Add(subStr.toInt())
    }
}


private sealed class Action() {
    open abstract fun act(int: Int): Int
}

private class Add(private val add: Int) : Action() {
    override fun act(int: Int): Int = int*10 + add
    override fun toString(): String {
        return "Add($add)"
    }

}

private class Mult(private val mult: Int) : Action() {
    override fun act(int: Int): Int = int * mult
    override fun toString(): String {
        return "Mult($mult)"
    }
}

private class Des(private val dec: Int) : Action() {
    override fun act(int: Int): Int = int / dec
    override fun toString(): String {
        return "Des($dec)"
    }
}

private class Back : Action() {
    override fun act(int: Int): Int = int / 10
    override fun toString(): String {
        return "Back"
    }
}

private class Oct : Action() {
    override fun act(int: Int): Int = int.toString(8).toInt()
    override fun toString(): String {
        return "Oct"
    }
}

private class Ch (private val from:String, private val  to:String) : Action() {

    override fun act(int: Int): Int = int.toString().replace(from, to).toInt()
    override fun toString(): String {
        return "Ch ($from->$to )"
    }
}
