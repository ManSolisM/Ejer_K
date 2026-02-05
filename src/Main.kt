//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    //println("Hello World!")
    //saludar()
    //concatenacion()
    //interpolar()
    //condicionar()
    //saludarAlumnos()
    /*val resultado = sumar(a = 5.9, b = 4.5)
    println(resultado)*/
    /*val result = condiciones(color = "Verde")
    println(result)*/
    /*val permiso = validarDatos(edad = 20, permiso = true)
    println(permiso)*/
    /*val valores = numMayors(a = 5, b = 5, c = 4)
    println(valores)*/
    /*val result = calcuDescuentos(montoTotal = 600.0, clienteFrecuente = true)
    println(result) */
    /*val notaArpobada = conversorNotas(nota = 100.0, curso = "Mate")
    println(notaArpobada)*/
    /*val valores = numMayors(a = 5, b = 10, c = 3)
    println(valores)
    val valores1 = numMayors(a = 7, b = 7, c = 4)
    println(valores)
    val valores2 = numMayors(a = -5, b = -5, c = -5)
    println(valores)
    val valores3 = numMayors(a = 0, b = -10, c = 5)
    println(valores)*/
    val result = calcuDescuentos(montoTotal = 600.0, clienteFrecuente = true)
    println(result)
    val result1 = calcuDescuentos(montoTotal = 300.0, clienteFrecuente = false)
    println(result)
    val result2 = calcuDescuentos(montoTotal = 45.0, clienteFrecuente = true)
    println(result)
    val result3 = calcuDescuentos(montoTotal = 150.0, clienteFrecuente = false)
    println(result)
}

fun numMayors(a: Int, b: Int, c: Int): String {
    if (a > b && a > c ) {
        return "$a A es mayor que $b y $c"
    }else if (b > a && b > c) {
        return "$b B es mayor que $a y $c"
    }else if (c > b && c > a) {
        return "$c C es mayor que $a y $b"
    }else if (a == b ) {
        return "empate entre $a y $b"
    }else if (a == c ) {
    return "empate entre $a y $c"
    }else if (c == b ) {
        return "empate entre $a y $b"
    }else if (c == b && b == a) {
        return "a, b y c son iguales: $b"
    }
    else{
        return "No se we"
    }
}


fun calcuDescuentos(montoTotal: Double, clienteFrecuente: Boolean): Double {
    if (clienteFrecuente) {
        if (montoTotal < 50.0) {
            return montoTotal * 0.95
        } else if (montoTotal >= 500.0) {
            return montoTotal * 0.75
        } else if (montoTotal >= 200.0) {
            return montoTotal * 0.85
        } else {
            return montoTotal * 0.90
        }
    } else {
        if (montoTotal < 200.0) {
            return montoTotal
        } else if (montoTotal >= 500.0) {
            return montoTotal * 0.85
        } else {
            return montoTotal * 0.90
        }
    }
}

fun conversorNotas (nota: Double, curso: String): String {
    if (nota <= 100.0 && nota >= 90.0) {
        return "Exelente, Curso: " + curso
    }else if (nota <= 98.9 && nota >= 80.0){
        return "Notable, Curso:  " + curso
    }else if (nota <= 79.9 && nota >= 70.0) {
        return "Aprobado, Curso: " + curso
    }else if (nota <= 69.9 && nota >= 60.0) {
        return "Aprobado minimo, Curso: " + curso
    }else{
        return "HAY CABRON"
    }
}


















//validar que una persona tenga permiso de conducir y ser mayor de edad
fun validarDatos(edad: Int, permiso: Boolean) : Boolean{
    if (edad >= 18 && permiso ) {
        return true
    }else {
        return false
    }
}
fun condiciones(color : String) : Int {
    var numero = 0
    if (color == "Verde"){
        numero = 1
    }else if(color == "Rojo"){
        numero = 2
    }else {
        numero = 0
    }
    return numero
}

fun sumar(a : Double, b : Double): Double {
    val sum = a + b
    return sum

}
fun saludarAlumnos(){
    val saludo = "Hola Alumnos"
    println(saludo)
}
fun condicionar(){
    val edad = 20
    if (edad >= 18) {
        println("Eres mayor de edad $edad")
    }else {
        println("Eres menor de edad $edad")
    }
}
fun interpolar(){
    val nombre = "Man"
    println("El nombre: $nombre")

}
fun concatenacion(){
    val nombre = "Man"
    val edad = 22
    val datos = "El nombre es " + nombre + " y la edad " + edad
    println(datos)
}
fun saludar(){
    println("Saludando")
}
