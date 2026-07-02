package com.example.prova_kotlin

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import java.util.Locale

class RelatorioActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_relatorio)

        val txtRelatorio = findViewById<TextView>(R.id.txtRelatorio)
        val btnVoltar = findViewById<MaterialButton>(R.id.btnVoltar)
        val operador = intent.getStringExtra("operador") ?: "NÃO INFORMADO"
        val linha = intent.getStringExtra("linha") ?: "NÃO INFORMADO"
        val pecas = intent.getIntExtra("pecas", 0)
        val tempoTotalSegundos = intent.getLongExtra("tempoTotal", 0L)
        val tempoMedio = intent.getDoubleExtra("tempoMedio", 0.0)

        val operadorCaps = operador.uppercase(Locale.ROOT)
        val linhaCaps = linha.uppercase(Locale.ROOT)

        val minutos = tempoTotalSegundos / 60
        val segundosRestantes = tempoTotalSegundos % 60
        val tempoTotalFormatado = "${minutos} min e ${segundosRestantes}s"

        val tempoMedioFormatado = String.format(Locale.US, "%.2f segundos", tempoMedio)

        val resumoTexto = """
            OPERADOR RESPONSÁVEL:
            $operadorCaps
            
            LINHA DE MONTAGEM:
            $linhaCaps
            
            TOTAL PRODUZIDO:
            $pecas unidades
            
            TEMPO TOTAL DE TURNO:
            $tempoTotalFormatado
            
            TEMPO MÉDIO (TAKT TIME):
            $tempoMedioFormatado
        """.trimIndent()

        txtRelatorio.text = resumoTexto
        btnVoltar.setOnClickListener {
            finish()
        }
    }
}