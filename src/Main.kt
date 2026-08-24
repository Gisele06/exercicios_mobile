fun main() {
    println("-----\uD80C\uDD9D \uD80C\uDD9F \uD80C\uDD9E-----")
    println("- exercício 1 - Par ou Ímpar - ")
    var x = 2
    x %= 2
    when (x) {
        0 -> println("O número: $x é Par")
        1 -> println("O número: $x é Ímpar")
    }

    //símbolos de peixinhos do print, por favor ignorar
    println("-----\uD80C\uDD9D \uD80C\uDD9F \uD80C\uDD9E-----")
    println("- exercício 2 - Positivo, Negativo ou Zero -")
    var n = 2

    if (n < 0) {
        println("O número $n é Negativo!")
    } else if (n > 0) {
        println("O número $n é Positivo!")
    }

    println("-----\uD80C\uDD9D \uD80C\uDD9F \uD80C\uDD9E-----")
    println("- exercício 3 - Idade -")
    val idade = 60

    when (idade) {
        in 0..12 -> println("Criança")
        in 12..17 -> println("Adolescente")
        in 18..59 -> println("Adulto")
        else -> println("Idoso")
    }

    println("-----\uD80C\uDD9D \uD80C\uDD9F \uD80C\uDD9E-----")
    println("- exercício 4 - Tabuada -")
    val a = 5
    var i = 0


    while (i <= 10) {
        println("$a x $i = ${a * i}")
        i++
    }

    println("-----\uD80C\uDD9D \uD80C\uDD9F \uD80C\uDD9E-----")
    println("- exercício 5 - Soma de números do Array -")


    println("-----\uD80C\uDD9D \uD80C\uDD9F \uD80C\uDD9E-----")
    println("- exercício 6 - Maior número de um array -")
    val array = arrayOf(1, 2, 3, 4)
    val maior = array.maxOrNull()
    println("O maior número do array é: $maior")


    println("-----\uD80C\uDD9D \uD80C\uDD9F \uD80C\uDD9E-----")
    println("- exercício 7 - Contagem Regressiva -")
    var inicio = 10

    while (inicio >= 0){
        println(inicio)
        inicio--
    }

    println("-----\uD80C\uDD9D \uD80C\uDD9F \uD80C\uDD9E-----")
    println("- exercício 8 - Soma de números pares -")
    val array2 = listOf(1, 2, 3, 4)


    println("-----\uD80C\uDD9D \uD80C\uDD9F \uD80C\uDD9E-----")
    println("- exercício 9 - Retornar dobro do valor -")
    calcularDobro(2)

    println("-----\uD80C\uDD9D \uD80C\uDD9F \uD80C\uDD9E-----")
    println("- exercício 10 - Calcular média -")
    calcularMedia(3,3,3)
}

fun calcularDobro(numero: Int){
    val calc = numero * 2
    println("O dobro de $numero é: $calc")
}

fun calcularMedia(nota1: Int, nota2: Int, nota3: Int){
    val notas = listOf(nota1, nota2, nota3)
    val calc = notas.sum()/notas.size

    println("A média do(a) aluno(a) é: $calc")
}