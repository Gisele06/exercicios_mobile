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
    } else {
        println("O número $n é Zero!")
    }

    println("-----\uD80C\uDD9D \uD80C\uDD9F \uD80C\uDD9E-----")
    println("- exercício 3 - Idade -")
    val idade = 60

    when (idade) {
        in 0..11 -> println("Criança")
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
    val array1 = arrayOf(1, 2, 3, 4)
    var result = 0

    for (produto in array1){
        result = produto + result
    }

    //var array1(1..100).toList()
    //como colocar os valores de forma automática no array

    println("A soma dos números do array é: $result")

    println("-----\uD80C\uDD9D \uD80C\uDD9F \uD80C\uDD9E-----")
    println("- exercício 6 - Maior número de um array -")
    val array = arrayOf(-5,-2,-3)
    val maiorValor = array.max()

    println("O maior número do array é: $maiorValor")

    println("-----\uD80C\uDD9D \uD80C\uDD9F \uD80C\uDD9E-----")
    println("- exercício 7 - Contagem Regressiva -")
    var contador = 10

    while (contador >= 0){
        println(contador)
        contador--
    }
    //ou for (numero in contador downTo 0) e printa o numero

    println("-----\uD80C\uDD9D \uD80C\uDD9F \uD80C\uDD9E-----")
    println("- exercício 8 - Soma de números pares -")
    val array2 = listOf(1, 2, 3, 4)
    var somaPares = 0
    var k = 0

    while (k < array2.size) {
        if (array2[k] % 2 == 0) {
            somaPares += array2[k]
        }
        k++
    }

    println("A soma dos números pares é: $somaPares")

    println("-----\uD80C\uDD9D \uD80C\uDD9F \uD80C\uDD9E-----")
    println("- exercício 9 - Retornar dobro do valor -")
    calcularDobro(2)

    println("-----\uD80C\uDD9D \uD80C\uDD9F \uD80C\uDD9E-----")
    println("- exercício 10 - Calcular média -")
    calcularMedia(3,3,3)

    println("-----\uD80C\uDD9D \uD80C\uDD9F \uD80C\uDD9E-----")
    println("- exercício 11 - Celsius para Fahrenheit -")
    calcularFahrenheit(25.0)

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

fun calcularFahrenheit(celsius: Double){
    val fahrenheit = (celsius * 1.8) + 32

    println("$celsius °C é igual a $fahrenheit °F")

}
