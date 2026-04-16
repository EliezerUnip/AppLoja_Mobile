package com.example.apploja.model

data class Parcela(
    var numero: Int,
    var valor: Double
) {
    override fun toString(): String {
        return "${numero}ª parcela: R$ %.2f".format(valor)
    }
}