fun main() {
    val palabras = listOf("Kotlin", "Android", "App", "Lambda", "UI", "Funcional")
    val pares = palabras.map { it.length } .filter { it % 2 == 0 }
    println(pares)

    //? Otra forma
    println("Otra forma (tupla)")
    val tupla = palabras.map { it to it.length } .filter { (n, l) -> l % 2 == 0 }
    println(tupla)
}