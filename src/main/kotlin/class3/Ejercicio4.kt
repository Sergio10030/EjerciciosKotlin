package class3
/*Pregunta 4 ([5] puntos)
Dos trenes salen al mismo tiempo de dos estaciones A y B, situadas a 400 kilómetros una de la otra. Si la
velocidad del tren que sale de A es de 80 km/h y la velocidad del tren que sale de B es de 70 km/h, ¿cuánto
tiempo tardaran en encontrarse si están en dirección opuesta y asumimos que en algún momento se
cruzaran?*/

fun main() {
    val distancia = 400.0
    val v1 = 80.0
    val v2 = 70.0

    val tiempo = distancia / (v1 + v2)

    println("Se encontrarán en $tiempo horas")
}
