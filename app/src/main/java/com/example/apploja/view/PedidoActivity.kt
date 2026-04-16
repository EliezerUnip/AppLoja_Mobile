package com.example.apploja.view

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.apploja.R
import com.example.apploja.model.Cliente
import com.example.apploja.model.ItemPedido
import com.example.apploja.model.Pedido
import com.example.apploja.model.Produto
import com.example.apploja.repository.DadosRepository

class PedidoActivity : AppCompatActivity() {

    private lateinit var edtCodigoPedido: EditText
    private lateinit var edtBuscarPedido: EditText
    private lateinit var btnBuscarPedido: Button

    private lateinit var spinnerCliente: Spinner
    private lateinit var spinnerProduto: Spinner

    private lateinit var edtValorUnitarioPedido: EditText
    private lateinit var edtQuantidadeItem: EditText
    private lateinit var btnAdicionarItem: Button

    private lateinit var txtListaItensPedido: TextView
    private lateinit var txtTotalItens: TextView
    private lateinit var txtValorTotalItens: TextView

    private lateinit var radioGroupPagamento: RadioGroup
    private lateinit var rbAvista: RadioButton
    private lateinit var rbAprazo: RadioButton

    private lateinit var edtQuantidadeParcelas: EditText
    private lateinit var btnGerarParcelas: Button
    private lateinit var txtListaParcelas: TextView

    private lateinit var txtValorFinalPedido: TextView
    private lateinit var btnConcluirPedido: Button

    private lateinit var pedidoAtual: Pedido

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pedido)

        iniciarComponentes()
        iniciarNovoPedido()
        carregarClientes()
        carregarProdutos()
        configurarEventos()
    }

    private fun iniciarComponentes() {
        edtCodigoPedido = findViewById(R.id.edtCodigoPedido)
        edtBuscarPedido = findViewById(R.id.edtBuscarPedido)
        btnBuscarPedido = findViewById(R.id.btnBuscarPedido)

        spinnerCliente = findViewById(R.id.spinnerCliente)
        spinnerProduto = findViewById(R.id.spinnerProduto)

        edtValorUnitarioPedido = findViewById(R.id.edtValorUnitarioPedido)
        edtQuantidadeItem = findViewById(R.id.edtQuantidadeItem)
        btnAdicionarItem = findViewById(R.id.btnAdicionarItem)

        txtListaItensPedido = findViewById(R.id.txtListaItensPedido)
        txtTotalItens = findViewById(R.id.txtTotalItens)
        txtValorTotalItens = findViewById(R.id.txtValorTotalItens)

        radioGroupPagamento = findViewById(R.id.radioGroupPagamento)
        rbAvista = findViewById(R.id.rbAvista)
        rbAprazo = findViewById(R.id.rbAprazo)

        edtQuantidadeParcelas = findViewById(R.id.edtQuantidadeParcelas)
        btnGerarParcelas = findViewById(R.id.btnGerarParcelas)
        txtListaParcelas = findViewById(R.id.txtListaParcelas)

        txtValorFinalPedido = findViewById(R.id.txtValorFinalPedido)
        btnConcluirPedido = findViewById(R.id.btnConcluirPedido)
    }

    private fun iniciarNovoPedido() {
        pedidoAtual = Pedido(DadosRepository.gerarCodigoPedido())
        edtCodigoPedido.setText(pedidoAtual.codigo.toString())

        txtListaItensPedido.text = "Nenhum item adicionado."
        txtTotalItens.text = "Total de itens: 0"
        txtValorTotalItens.text = "Valor total dos itens: R$ 0,00"
        txtValorFinalPedido.text = "Valor final do pedido: R$ 0,00"
        txtListaParcelas.text = "Sem parcelas."

        edtQuantidadeItem.text.clear()
        edtBuscarPedido.text.clear()
        edtQuantidadeParcelas.text.clear()

        radioGroupPagamento.clearCheck()
        edtQuantidadeParcelas.visibility = View.GONE
        btnGerarParcelas.visibility = View.GONE
        txtListaParcelas.visibility = View.GONE
        edtValorUnitarioPedido.setText("")
    }

    private fun carregarClientes() {
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            DadosRepository.listaClientes
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerCliente.adapter = adapter
    }

    private fun carregarProdutos() {
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            DadosRepository.listaProdutos
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerProduto.adapter = adapter

        if (DadosRepository.listaProdutos.isNotEmpty()) {
            val produtoSelecionado = spinnerProduto.selectedItem as Produto
            edtValorUnitarioPedido.setText("R$ %.2f".format(produtoSelecionado.valorUnitario))
        }
    }

    private fun configurarEventos() {
        spinnerProduto.setOnItemSelectedListener(object : android.widget.AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: android.widget.AdapterView<*>?, view: View?, position: Int, id: Long) {
                val produtoSelecionado = spinnerProduto.selectedItem as Produto
                edtValorUnitarioPedido.setText("R$ %.2f".format(produtoSelecionado.valorUnitario))
            }

            override fun onNothingSelected(parent: android.widget.AdapterView<*>?) {
            }
        })

        radioGroupPagamento.setOnCheckedChangeListener { _, checkedId ->
            if (checkedId == R.id.rbAprazo) {
                edtQuantidadeParcelas.visibility = View.VISIBLE
                btnGerarParcelas.visibility = View.VISIBLE
                txtListaParcelas.visibility = View.VISIBLE
            } else {
                edtQuantidadeParcelas.visibility = View.GONE
                btnGerarParcelas.visibility = View.GONE
                txtListaParcelas.visibility = View.GONE
                pedidoAtual.quantidadeParcelas = 0
                pedidoAtual.parcelas.clear()
                txtListaParcelas.text = "Sem parcelas."
                atualizarResumoPedido()
            }
        }

        btnAdicionarItem.setOnClickListener {
            adicionarItemAoPedido()
        }

        btnGerarParcelas.setOnClickListener {
            gerarParcelasPedido()
        }

        btnConcluirPedido.setOnClickListener {
            concluirPedido()
        }

        btnBuscarPedido.setOnClickListener {
            buscarPedidoPorCodigo()
        }
    }

    private fun adicionarItemAoPedido() {
        if (DadosRepository.listaClientes.isEmpty()) {
            Toast.makeText(this, "Cadastre pelo menos um cliente primeiro", Toast.LENGTH_SHORT).show()
            return
        }

        if (DadosRepository.listaProdutos.isEmpty()) {
            Toast.makeText(this, "Cadastre pelo menos um produto primeiro", Toast.LENGTH_SHORT).show()
            return
        }

        val quantidadeTexto = edtQuantidadeItem.text.toString().trim()

        if (quantidadeTexto.isEmpty()) {
            edtQuantidadeItem.error = "Informe a quantidade"
            edtQuantidadeItem.requestFocus()
            return
        }

        val quantidade = quantidadeTexto.toIntOrNull()

        if (quantidade == null || quantidade <= 0) {
            edtQuantidadeItem.error = "Quantidade deve ser maior que zero"
            edtQuantidadeItem.requestFocus()
            return
        }

        val clienteSelecionado = spinnerCliente.selectedItem as Cliente
        val produtoSelecionado = spinnerProduto.selectedItem as Produto

        pedidoAtual.cliente = clienteSelecionado

        val item = ItemPedido(
            produtoSelecionado,
            quantidade,
            produtoSelecionado.valorUnitario
        )

        pedidoAtual.adicionarItem(item)

        edtQuantidadeItem.text.clear()
        atualizarResumoPedido()
    }

    private fun gerarParcelasPedido() {
        if (!rbAprazo.isChecked) {
            Toast.makeText(this, "Selecione pagamento a prazo", Toast.LENGTH_SHORT).show()
            return
        }

        if (pedidoAtual.itens.isEmpty()) {
            Toast.makeText(this, "Adicione itens antes de gerar parcelas", Toast.LENGTH_SHORT).show()
            return
        }

        val parcelasTexto = edtQuantidadeParcelas.text.toString().trim()

        if (parcelasTexto.isEmpty()) {
            edtQuantidadeParcelas.error = "Informe a quantidade de parcelas"
            edtQuantidadeParcelas.requestFocus()
            return
        }

        val qtdParcelas = parcelasTexto.toIntOrNull()

        if (qtdParcelas == null || qtdParcelas <= 0) {
            edtQuantidadeParcelas.error = "Quantidade de parcelas inválida"
            edtQuantidadeParcelas.requestFocus()
            return
        }

        pedidoAtual.condicaoPagamento = "aprazo"
        pedidoAtual.quantidadeParcelas = qtdParcelas
        pedidoAtual.gerarParcelas()

        txtListaParcelas.text = pedidoAtual.getResumoParcelas()
        atualizarResumoPedido()
    }

    private fun concluirPedido() {
        if (DadosRepository.listaClientes.isEmpty()) {
            Toast.makeText(this, "Cadastre clientes primeiro", Toast.LENGTH_SHORT).show()
            return
        }

        if (pedidoAtual.cliente == null) {
            val clienteSelecionado = spinnerCliente.selectedItem as? Cliente
            pedidoAtual.cliente = clienteSelecionado
        }

        if (pedidoAtual.cliente == null) {
            Toast.makeText(this, "Selecione um cliente", Toast.LENGTH_SHORT).show()
            return
        }

        if (pedidoAtual.itens.isEmpty()) {
            Toast.makeText(this, "Adicione ao menos um item ao pedido", Toast.LENGTH_SHORT).show()
            return
        }

        if (!rbAvista.isChecked && !rbAprazo.isChecked) {
            Toast.makeText(this, "Selecione a condição de pagamento", Toast.LENGTH_SHORT).show()
            return
        }

        if (rbAvista.isChecked) {
            pedidoAtual.condicaoPagamento = "avista"
            pedidoAtual.quantidadeParcelas = 0
            pedidoAtual.parcelas.clear()
        }

        if (rbAprazo.isChecked) {
            if (pedidoAtual.quantidadeParcelas <= 0 || pedidoAtual.parcelas.isEmpty()) {
                Toast.makeText(this, "Gere as parcelas antes de concluir", Toast.LENGTH_SHORT).show()
                return
            }
            pedidoAtual.condicaoPagamento = "aprazo"
        }

        DadosRepository.listaPedidos.add(pedidoAtual)

        Toast.makeText(
            this,
            "Pedido cadastrado com sucesso. Número: ${pedidoAtual.codigo}",
            Toast.LENGTH_LONG
        ).show()

        iniciarNovoPedido()
        carregarClientes()
        carregarProdutos()
    }

    private fun buscarPedidoPorCodigo() {
        val codigoTexto = edtBuscarPedido.text.toString().trim()

        if (codigoTexto.isEmpty()) {
            edtBuscarPedido.error = "Informe o código do pedido"
            edtBuscarPedido.requestFocus()
            return
        }

        val codigo = codigoTexto.toIntOrNull()

        if (codigo == null || codigo <= 0) {
            edtBuscarPedido.error = "Código inválido"
            edtBuscarPedido.requestFocus()
            return
        }

        val pedidoEncontrado = DadosRepository.buscarPedidoPorCodigo(codigo)

        if (pedidoEncontrado == null) {
            Toast.makeText(this, "Pedido não encontrado", Toast.LENGTH_SHORT).show()
            return
        }

        exibirPedidoEncontrado(pedidoEncontrado)
    }

    private fun exibirPedidoEncontrado(pedido: Pedido) {
        edtCodigoPedido.setText(pedido.codigo.toString())

        txtListaItensPedido.text = pedido.getResumoItens()
        txtTotalItens.text = "Total de itens: ${pedido.getTotalItens()}"
        txtValorTotalItens.text = "Valor total dos itens: R$ %.2f".format(pedido.getValorTotalItens())
        txtValorFinalPedido.text = "Valor final do pedido: R$ %.2f".format(pedido.getValorFinalPedido())

        if (pedido.condicaoPagamento.equals("aprazo", true)) {
            rbAprazo.isChecked = true
            edtQuantidadeParcelas.visibility = View.VISIBLE
            btnGerarParcelas.visibility = View.VISIBLE
            txtListaParcelas.visibility = View.VISIBLE
            edtQuantidadeParcelas.setText(pedido.quantidadeParcelas.toString())
            txtListaParcelas.text = pedido.getResumoParcelas()
        } else {
            rbAvista.isChecked = true
            edtQuantidadeParcelas.visibility = View.GONE
            btnGerarParcelas.visibility = View.GONE
            txtListaParcelas.visibility = View.GONE
        }
    }

    private fun atualizarResumoPedido() {
        txtListaItensPedido.text = pedidoAtual.getResumoItens()
        txtTotalItens.text = "Total de itens: ${pedidoAtual.getTotalItens()}"
        txtValorTotalItens.text = "Valor total dos itens: R$ %.2f".format(pedidoAtual.getValorTotalItens())

        if (rbAvista.isChecked) {
            pedidoAtual.condicaoPagamento = "avista"
        } else if (rbAprazo.isChecked) {
            pedidoAtual.condicaoPagamento = "aprazo"
        }

        txtValorFinalPedido.text = "Valor final do pedido: R$ %.2f".format(pedidoAtual.getValorFinalPedido())
    }
}