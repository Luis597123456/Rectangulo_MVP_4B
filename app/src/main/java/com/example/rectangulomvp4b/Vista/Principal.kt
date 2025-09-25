package com.example.rectangulomvp4b

import com.example.rectangulomvp4b.Presenter.RectanguloPresenter
import com.example.rectangulomvp4b.View.RectanguloView

fun main() {
    val vista = RectanguloView()
    val presentador = RectanguloPresenter(vista)
    vista.setPresenter(presentador)

    println("===Calculadora de Rectángulos MVP ===")
    vista.inicio()
}