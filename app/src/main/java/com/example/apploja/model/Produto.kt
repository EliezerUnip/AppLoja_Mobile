package com.example.apploja.model

data class Produto(
    var codigo: Int,
    var descricao: String,
    var valorUnitario: Double
) {
    override fun toString(): String {
        return "$codigo - $descricao - R$ %.2f".format(valorUnitario)
    }
}