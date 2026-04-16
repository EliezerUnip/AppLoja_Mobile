package com.example.apploja.model

data class Cliente(
    var nome: String,
    var cpf: String
) {
    override fun toString(): String {
        return "$nome - CPF: $cpf"
    }
}