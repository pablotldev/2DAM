class Producto(val nombre: String, val stock: Int)

fun main() {
    val prods = listOf<Producto>(
        Producto("Teclado", 10),
        Producto("Ratón", 2),
        Producto("Monitor", 1),
        Producto("GPU", 0),
        Producto("CPU", 15)
    )
    val lowStock = prods.filter { it.stock < 5 } .forEach { println("AVISO: Quedan solo ${it.stock} uds de ${it.nombre}") }
}