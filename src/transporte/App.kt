package transporte

fun main() {
    val app = TransporteApp()
    app.run()
}

class TransporteApp {
    private val vehiculos = mutableListOf<Vehiculo>()
    private val conductores = mutableListOf<Conductor>()

    fun run() {
        println("=== SISTEMA DE TRANSPORTE (POO en Kotlin) ===")
        loop@ while (true) {
            menu()
            when (readLine()?.trim()) {
                "1" -> registrarBus()
                "2" -> registrarAuto()
                "3" -> registrarConductorBus()
                "4" -> registrarConductorAuto()
                "5" -> listarVehiculos()
                "6" -> listarConductores()
                "7" -> accionesConductores()
                "8" -> {
                    println("Saliendo del sistema de transporte...")
                    break@loop
                }
                else -> println("Opción inválida, intente de nuevo.")
            }
        }
    }

    private fun menu() {
        println("\nSeleccione una opción:")
        println("1) Registrar Bus")
        println("2) Registrar Auto")
        println("3) Registrar Conductor de Bus")
        println("4) Registrar Conductor de Auto")
        println("5) Listar Vehículos")
        println("6) Listar Conductores")
        println("7) Mostrar acciones de conductores")
        println("8) Salir")
        print("> ")
    }

    private fun registrarBus() {
        print("Marca del bus: ")
        val marca = readLine() ?: "BusX"
        print("Velocidad máxima: ")
        val velocidad = readLine()?.toIntOrNull() ?: 90
        print("Capacidad de pasajeros: ")
        val cap = readLine()?.toIntOrNull() ?: 40
        print("Número de rutas: ")
        val rutas = readLine()?.toIntOrNull() ?: 2
        vehiculos.add(Bus(marca, velocidad, cap, rutas))
    }

    private fun registrarAuto() {
        print("Marca del auto: ")
        val marca = readLine() ?: "AutoX"
        print("Velocidad máxima: ")
        val velocidad = readLine()?.toIntOrNull() ?: 180
        print("Capacidad de pasajeros: ")
        val cap = readLine()?.toIntOrNull() ?: 4
        print("Tipo (sedán, SUV, deportivo): ")
        val tipo = readLine() ?: "sedán"
        vehiculos.add(Auto(marca, velocidad, cap, tipo))
    }

    private fun registrarConductorBus() {
        print("ID del conductor: ")
        val id = readLine()?.toIntOrNull() ?: 0
        print("Nombre del conductor: ")
        val nombre = readLine() ?: "ConductorBus"
        conductores.add(ConductorBus(id, nombre))
    }

    private fun registrarConductorAuto() {
        print("ID del conductor: ")
        val id = readLine()?.toIntOrNull() ?: 0
        print("Nombre del conductor: ")
        val nombre = readLine() ?: "ConductorAuto"
        conductores.add(ConductorAuto(id, nombre))
    }

    private fun listarVehiculos() {
        if (vehiculos.isEmpty()) {
            println("No hay vehículos registrados.")
        } else {
            vehiculos.forEach { it.mostrarInfo() }
        }
    }

    private fun listarConductores() {
        if (conductores.isEmpty()) {
            println("No hay conductores registrados.")
        } else {
            conductores.forEach { it.mostrarRol() }
        }
    }

    private fun accionesConductores() {
        if (conductores.isEmpty()) {
            println("No hay conductores para mostrar acciones.")
        } else {
            conductores.forEach {
                it.mostrarRol()
                if (it is AccionConductor) {
                    it.conducir()
                    it.estacionar()
                }
            }
        }
    }
}
