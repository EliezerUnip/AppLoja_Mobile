package com.example.apploja.model

data class ItemPedido(
    var produto: Produto,
    var quantidade: Int,
    var valorUnitario: Double
) {

    fun getSubtotal(): Double {
        return quantidade * valorUnitario
    }

    override fun toString(): String {
        return "${produto.descricao} | Qtd: $quantidade | Unit: R$ %.2f | Subtotal: R$ %.2f"
            .format(valorUnitario, getSubtotal())
    }
}
