package transporte
// Interfaz
interface AccionConductor {
    fun conducir()
    fun estacionar()
}
// Clase abstracta
abstract class Conductor(open val id: Int, open val nombre: String) {
    abstract fun mostrarRol()
}
// Clases concretas
class ConductorBus(id: Int, nombre: String) : Conductor(id, nombre), AccionConductor {
    override fun mostrarRol() {
        println("Conductor de Bus: $nombre (ID $id)")
    }
    override fun conducir() {
        println("$nombre conduce un bus en su ruta asignada.")
    }
    override fun estacionar() {
        println("$nombre estaciona el bus en el terminal.")
    }
}
class ConductorAuto(id: Int, nombre: String) : Conductor(id, nombre), AccionConductor {
    override fun mostrarRol() {
        println("Conductor de Auto: $nombre (ID $id)")
    }

    override fun conducir() {
        println("$nombre conduce un auto particular por la ciudad.")
    }

    override fun estacionar() {
        println("$nombre estaciona el auto en un garaje.")
    }
}

