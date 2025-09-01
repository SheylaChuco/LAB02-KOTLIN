package transporte

open class Vehiculo(
    open var marca: String,
    open var velocidadMaxima: Int,
    open var capacidad: Int
) {
    // consumo calculado en getter
    open var consumo: Double
        get() = (velocidadMaxima * capacidad) / 100.0
        set(_) {} // no se modifica directamente

    init {
        println("Vehículo $marca creado (capacidad: $capacidad, velocidad: $velocidadMaxima km/h)")
    }

    open fun mostrarInfo() {
        println("Vehículo: $marca - Velocidad: $velocidadMaxima km/h - Capacidad: $capacidad - Consumo: $consumo L/100km")
    }

    // Constructor secundario
    constructor(marca: String, pasajeros: Int) : this(marca, 120, pasajeros)
}

// Subclase Bus
class Bus(marca: String, velocidadMaxima: Int, capacidad: Int, var numeroDeRutas: Int) :
    Vehiculo(marca, velocidadMaxima, capacidad) {

    override var consumo: Double
        get() = (velocidadMaxima * capacidad) / 80.0
        set(_) {}

    override fun mostrarInfo() {
        println("Bus $marca - Capacidad: $capacidad pasajeros - Rutas: $numeroDeRutas - Consumo: $consumo L/100km")
    }
}

// Subclase Auto
class Auto(marca: String, velocidadMaxima: Int, capacidad: Int, var tipo: String) :
    Vehiculo(marca, velocidadMaxima, capacidad) {

    override var consumo: Double
        get() = (velocidadMaxima * capacidad) / 120.0
        set(_) {}

    override fun mostrarInfo() {
        println("Auto $marca - Tipo: $tipo - Velocidad: $velocidadMaxima km/h - Consumo: $consumo L/100km")
    }
}

