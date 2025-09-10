package class3
/*Pregunta 2 ([5] puntos)
Realizar un algoritmo en que me permita hallar la suma de los n números consecutivos.*/

fun main() {
    println("Ingresar n:")
    val n = readLine()!!.toInt()

    var suma = 0
    var i = 1

    while (i <= n) {
        suma += i
        i++
    }

    println("La suma de los $n números consecutivos es: $suma")
}
