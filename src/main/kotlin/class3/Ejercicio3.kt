package class3

import kotlin.math.sqrt

/*Pregunta 3 ([5] puntos)
Diseñar un algoritmo que permita calcular la suma de los primeros N términos de la siguiente serie:
1 - 1/√3 + 1/√5 - 1/√7 +…
*/

import kotlin.math.sqrt

fun main() {
    println("Ingrese N:")
    val n = readLine()!!.toInt()

    var suma = 1.0
    var signo = -1.0
    var denominador = 3

    var i = 2
    while (i <= n) {
        suma += signo * (1 / sqrt(denominador.toDouble()))

        signo *= -1
        denominador += 2
        i++
    }

    println("La suma de los $n términos es: $suma")
}
