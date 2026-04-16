package com.example.apploja.view

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.apploja.R
import kotlin.jvm.java

class MenuActivity : AppCompatActivity() {

    private lateinit var btnCliente: Button
    private lateinit var btnProduto: Button
    private lateinit var btnPedido: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        btnCliente = findViewById(R.id.btnCliente)
        btnProduto = findViewById(R.id.btnProduto)
        btnPedido = findViewById(R.id.btnPedido)

        btnCliente.setOnClickListener {
            startActivity(Intent(this, ClienteActivity::class.java))
        }

        btnProduto.setOnClickListener {
            startActivity(Intent(this, ProdutoActivity::class.java))
        }

        btnPedido.setOnClickListener {
            startActivity(Intent(this, PedidoActivity::class.java))
        }
    }
}