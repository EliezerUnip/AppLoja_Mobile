package com.example.apploja.repository

import com.example.apploja.model.Cliente
import com.example.apploja.model.Pedido
import com.example.apploja.model.Produto

object DadosRepository {

    val listaClientes = mutableListOf<Cliente>()
    val listaProdutos = mutableListOf<Produto>()
    val listaPedidos = mutableListOf<Pedido>()

    private var proximoCodigoPedido = 1

    fun gerarCodigoPedido(): Int {
        return proximoCodigoPedido++
    }

    fun buscarPedidoPorCodigo(codigo: Int): Pedido? {
        for (pedido in listaPedidos) {
            if (pedido.codigo == codigo) {
                return pedido
            }
        }
        return null
    }
}