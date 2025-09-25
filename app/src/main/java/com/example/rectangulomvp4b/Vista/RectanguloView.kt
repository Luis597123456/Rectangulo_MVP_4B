package com.example.rectangulomvp4b.View

import com.example.rectangulomvp4b.Contract.RectanguloContract

class RectanguloView : RectanguloContract.RectanguloView {

    private lateinit var presenter: RectanguloContract.RectanguloPresenter

    fun setPresenter(presentador: RectanguloContract.RectanguloPresenter) {
        presenter = presentador
    }

    fun inicio() {
        var opcion: String

        do {
            println("---Calculadora de Rectángulos---")
            println("Captura la base del rectángulo:")
            val base = readln().toFloatOrNull() ?: 0f
            println("Captura la altura del rectángulo:")
            val altura = readln().toFloatOrNull() ?: 0f

            println("\n... Menú de opciones ...")
            println("[1] Calcular Área")
            println("[2] Calcular Perímetro")
            println("[3] Calcular tipo de Rectángulo")
            println("[4] Salir")
            print("Selecciona una opción: ")

            opcion = readln().toString()

            when (opcion) {
                "1" -> presenter.CalcularArea(base, altura)
                "2" -> presenter.CalcularPerimetro(base, altura)
                "3" -> presenter.CalcularTipoRectangulo(base, altura)
                "4" -> {
                    println("¡Hasta pronto!")
                    return
                }
                else -> println("Opción no válida. Intenta de nuevo.")
            }

            println() // Línea en blanco para separar iteraciones
        } while (opcion != "4")
    }

    override fun ShowArea(area: Float) {
        println("El área del rectángulo es: ${"%.2f".format(area)} unidades cuadradas")
    }

    override fun ShowPerimetro(perimetro: Float) {
        println("El perímetro del rectángulo es: ${"%.2f".format(perimetro)} unidades")
    }

    override fun ShowTipoRectangulo(tipo: String) {
        println("El tipo de rectángulo es: $tipo")
    }

    override fun ShowError(mensaje: String) {
        println("Error: $mensaje")
    }
}