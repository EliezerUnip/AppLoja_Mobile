package com.example.apploja.model

class Pedido(
    var codigo: Int
) {
    var cliente: Cliente? = null
    var condicaoPagamento: String = ""
    var quantidadeParcelas: Int = 0

    val itens = mutableListOf<ItemPedido>()
    val parcelas = mutableListOf<Parcela>()

    fun adicionarItem(item: ItemPedido) {
        itens.add(item)
    }

    fun getTotalItens(): Int {
        var total = 0
        for (item in itens) {
            total += item.quantidade
        }
        return total
    }

    fun getValorTotalItens(): Double {
        var total = 0.0
        for (item in itens) {
            total += item.getSubtotal()
        }
        return total
    }

    fun getValorFinalPedido(): Double {
        var total = getValorTotalItens()

        if (condicaoPagamento.equals("avista", true)) {
            total *= 0.95
        } else if (condicaoPagamento.equals("aprazo", true)) {
            total *= 1.05
        }

        return total
    }

    fun gerarParcelas() {
        parcelas.clear()

        if (condicaoPagamento.equals("aprazo", true) && quantidadeParcelas > 0) {
            val valorParcela = getValorFinalPedido() / quantidadeParcelas

            for (i in 1..quantidadeParcelas) {
                parcelas.add(Parcela(i, valorParcela))
            }
        }
    }

    fun getResumoItens(): String {
        if (itens.isEmpty()) {
            return "Nenhum item adicionado."
        }

        var texto = ""
        for (item in itens) {
            texto += item.toString() + "\n"
        }
        return texto
    }

    fun getResumoParcelas(): String {
        if (parcelas.isEmpty()) {
            return "Sem parcelas."
        }

        var texto = ""
        for (parcela in parcelas) {
            texto += parcela.toString() + "\n"
        }
        return texto
    }
}