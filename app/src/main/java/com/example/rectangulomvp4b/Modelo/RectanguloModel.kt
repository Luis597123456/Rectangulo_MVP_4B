package com.example.rectangulomvp4b.Model

import com.example.rectangulomvp4b.Contract.RectanguloContract

class RectanguloModel : RectanguloContract.RectanguloModel {

    override fun CalcularArea(base: Float, altura: Float): Float {
        return base * altura
    }
    override fun CalcularPerimetro(base: Float, altura: Float): Float {
        return 2 * (base + altura)
    }

    override fun CalcularTipoRectangulo(base: Float, altura: Float): String {
        return when {
            base == altura -> "Cuadrado"
            base > altura -> "Rectángulo Horizontal"
            else -> "Rectángulo Vertical"
        }
    }

    override fun ValidarRectangulo(base: Float, altura: Float): Boolean {
        return base > 0 && altura > 0
    }
}