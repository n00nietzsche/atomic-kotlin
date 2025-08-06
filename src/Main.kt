fun main() {
    problem1()
    problem2()
    problem3()
    problem4()
    problem5()
    problem6()
    problem7()
    problem8()
    problem9(90)
    problem10()
    problem11()
    problem12()
    problem13()
    problem14()
    problem15()
    problem16()
    problem17()
}

fun problem17() {
    for (i in 10 downTo 1) {
        println(i)
    }
}

fun problem16() {
    var sum = 0

    for (i in 1..10) {
        sum += i
    }

    println(sum)
}

fun problem15() {
    val n = 7
    val result = if (n % 2 == 0) "even" else "odd"
    println(result)
}

fun problem14() {
    for (i in 1..5) {
        print("${i*i} ")
    }
    println()
}

fun problem13() {
    val s = "banana"
    var count = 0

    for (i in s) {
        if (i == 'a') {
            count++
        }
    }

    println(count)
}

fun problem12() {
    for (i in 1.. 10) {
        if (i % 2 == 0) {
            println(i)
        }
    }
}

fun problem11() {
    var i = 0
    while (i < 4) {
        println(i)
        i++
    }
}

fun problem10() {
    for (i in 1..3) {
        println(i)
    }
}

fun problem9(score: Int) =
    if (score >= 90) {
        println("A")
    } else if (score >= 80) {
        println("B")
    } else {
        println("C")
    }

fun problem8() {
    val x = 1
    println("Value is: ${x + 1}")
}

fun problem7() {
    var withLineBreak = """
        삼중 큰따옴표는 줄넘김이 되고,
        그냥 큰 따옴표와 다르게 \ 이스케이프도 필요 없습니다.
    """.trimIndent()

    println(withLineBreak)
}

fun problem6() {
    println(Int.MAX_VALUE)
}

fun problem5() {
    val number = 1.23
    println(number::class.simpleName) // Double
}

fun problem4() {
    val char = 'A'
    println(char::class.simpleName) // Char
}

fun problem3() {
    val isDone = false
    println(isDone::class.simpleName) // Boolean
}

fun problem2() {
    val s = "Kotlin"
    println("Hello, $s!")
}

fun problem1() {
    val a = 5
    val b = 2.5
    println(a + b) // 7.5
}