package pnm.tigade.kotlinfundamentals

import android.graphics.Color

fun main() {
    val coins: (Int) -> String = { "$it quarters" }

    println(coins(10))

}
fun checkprime(x: Any) {
    when (x) {
        2,3,5,7 -> println("1. x is a prime number between 1 and 10.")
        in 1..10 -> println("2. x is a number between 1 and 10, but not a prime number.")
        is Int -> println("3. x is an integer number, but not between 1 and 10.")
        else -> println("4. x isn't a number between 1 and 10.")
    }

}

fun checklight(light: String) {
    if (light == "Green") {
        println("Go")
    } else {
        println("Wait")
    }

    val message = if (light == "Green") "Go" else "Wait"
    println(message)
}