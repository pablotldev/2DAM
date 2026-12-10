class Empleado(val nombre: String, val departamento: String, val salario: Double)

fun main() {
    val empleados = listOf<Empleado>(
        Empleado("Periko", "IT", 1500.3),
        Empleado("Juan", "IT", 1500.3),
        Empleado("Yesenia", "Ventas", 1500.3),
        Empleado("Paloma", "RRHH", 1500.3),
        Empleado("Pablo", "CEO", 5000.3),
        )
    val emplNomMayus = empleados.filter { it.departamento.equals("IT", ignoreCase = true) } .map { it.nombre.uppercase() }
    println(emplNomMayus)
}