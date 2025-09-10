package class3

/*Pregunta 1 ([5] puntos)
Al final de un curso se desea saber cuál ha sido el alumno con la mejor nota promedio y cuantos suspendidos
hay. Se sabe que este año entraron 20 alumnos y que todos tienen 3 asignaturas. Desarrolla un algoritmo
que pueda dar el nombre y el promedio del mejor alumno, y el número de suspendidos. Nota: se aprueba
con 12 de nota.*/


fun main() {
        var mejorNombre = ""
        var mejorPromedio = 0.0
        var suspendidos = 0

        var contador = 1
        while (contador <= 20) {
                println("Ingrese nombre del alumno $contador:")
                val nombre = readLine()!!

                println("Ingrese nota 1:")
                val n1 = readLine()!!.toDouble()
                println("Ingrese nota 2:")
                val n2 = readLine()!!.toDouble()
                println("Ingrese nota 3:")
                val n3 = readLine()!!.toDouble()

                val promedio = (n1 + n2 + n3) / 3

                if (promedio > mejorPromedio) {
                        mejorPromedio = promedio
                        mejorNombre = nombre
                }

                if (promedio < 12) {
                        suspendidos++
                }

                contador++
        }

        println("El mejor alumno es $mejorNombre con promedio $mejorPromedio")
        println("Cantidad de suspendidos: $suspendidos")
}

