package com.example.apploja.view

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.apploja.R
import com.example.apploja.model.Cliente
import com.example.apploja.repository.DadosRepository

class ClienteActivity : AppCompatActivity() {

    private lateinit var edtNomeCliente: EditText
    private lateinit var edtCpfCliente: EditText
    private lateinit var btnSalvarCliente: Button
    private lateinit var txtListaClientes: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cliente)

        edtNomeCliente = findViewById(R.id.edtNomeCliente)
        edtCpfCliente = findViewById(R.id.edtCpfCliente)
        btnSalvarCliente = findViewById(R.id.btnSalvarCliente)
        txtListaClientes = findViewById(R.id.txtListaClientes)

        btnSalvarCliente.setOnClickListener {
            salvarCliente()
        }

        atualizarListaClientes()
    }

    private fun salvarCliente() {
        val nome = edtNomeCliente.text.toString().trim()
        val cpf = edtCpfCliente.text.toString().trim()

        if (nome.isEmpty()) {
            edtNomeCliente.error = "Informe o nome do cliente"
            edtNomeCliente.requestFocus()
            return
        }

        if (cpf.isEmpty()) {
            edtCpfCliente.error = "Informe o CPF do cliente"
            edtCpfCliente.requestFocus()
            return
        }

        val cliente = Cliente(nome, cpf)
        DadosRepository.listaClientes.add(cliente)

        Toast.makeText(this, "Cliente cadastrado com sucesso", Toast.LENGTH_SHORT).show()

        edtNomeCliente.text.clear()
        edtCpfCliente.text.clear()

        atualizarListaClientes()
    }

    private fun atualizarListaClientes() {
        if (DadosRepository.listaClientes.isEmpty()) {
            txtListaClientes.text = "Nenhum cliente cadastrado."
            return
        }

        var texto = ""

        for (cliente in DadosRepository.listaClientes) {
            texto += cliente.toString() + "\n"
        }

        txtListaClientes.text = texto
    }
}