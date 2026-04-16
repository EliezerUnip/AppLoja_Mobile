package com.example.apploja.view

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.apploja.R
import com.example.apploja.model.Produto
import com.example.apploja.repository.DadosRepository

class ProdutoActivity : AppCompatActivity() {

    private lateinit var edtCodigoProduto: EditText
    private lateinit var edtDescricaoProduto: EditText
    private lateinit var edtValorProduto: EditText
    private lateinit var btnSalvarProduto: Button
    private lateinit var txtListaProdutos: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_produto)

        edtCodigoProduto = findViewById(R.id.edtCodigoProduto)
        edtDescricaoProduto = findViewById(R.id.edtDescricaoProduto)
        edtValorProduto = findViewById(R.id.edtValorProduto)
        btnSalvarProduto = findViewById(R.id.btnSalvarProduto)
        txtListaProdutos = findViewById(R.id.txtListaProdutos)

        btnSalvarProduto.setOnClickListener {
            salvarProduto()
        }

        atualizarListaProdutos()
    }

    private fun salvarProduto() {
        val codigoTexto = edtCodigoProduto.text.toString().trim()
        val descricao = edtDescricaoProduto.text.toString().trim()
        val valorTexto = edtValorProduto.text.toString().trim()

        if (codigoTexto.isEmpty()) {
            edtCodigoProduto.error = "Informe o código"
            edtCodigoProduto.requestFocus()
            return
        }

        if (descricao.isEmpty()) {
            edtDescricaoProduto.error = "Informe a descrição"
            edtDescricaoProduto.requestFocus()
            return
        }

        if (valorTexto.isEmpty()) {
            edtValorProduto.error = "Informe o valor unitário"
            edtValorProduto.requestFocus()
            return
        }

        val codigo = codigoTexto.toIntOrNull()
        if (codigo == null || codigo <= 0) {
            edtCodigoProduto.error = "Código inválido"
            edtCodigoProduto.requestFocus()
            return
        }

        val valor = valorTexto.toDoubleOrNull()
        if (valor == null || valor <= 0.0) {
            edtValorProduto.error = "Valor deve ser maior que zero"
            edtValorProduto.requestFocus()
            return
        }

        val produto = Produto(codigo, descricao, valor)
        DadosRepository.listaProdutos.add(produto)

        Toast.makeText(this, "Produto cadastrado com sucesso", Toast.LENGTH_SHORT).show()

        edtCodigoProduto.text.clear()
        edtDescricaoProduto.text.clear()
        edtValorProduto.text.clear()

        atualizarListaProdutos()
    }

    private fun atualizarListaProdutos() {
        if (DadosRepository.listaProdutos.isEmpty()) {
            txtListaProdutos.text = "Nenhum produto cadastrado."
            return
        }

        var texto = ""

        for (produto in DadosRepository.listaProdutos) {
            texto += produto.toString() + "\n"
        }

        txtListaProdutos.text = texto
    }
}