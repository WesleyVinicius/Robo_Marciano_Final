package com.example.robomarcianoapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class RespostaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resposta)

        val tvResposta = findViewById<TextView>(R.id.tvRespostaMarciano)
        val btnVoltar = findViewById<Button>(R.id.btnVoltar)

        // Recebe a mensagem que veio da MainActivity
        val mensagemRecebida = intent.getStringExtra("MENSAGEM") ?: ""

        // Instancia a nossa ação personalizada exigida na classe Premium
        val acaoNoApp = object : AcaoPersonalizada {
            override fun executar() {
                Toast.makeText(this@RespostaActivity, "SISTEMA: Ação personalizada!", Toast.LENGTH_LONG).show()
            }
        }

        val robo = RoboMarcianoPremium(acaoNoApp)

        // Lógica de Parser Matemático adaptada para o Android
        val partes = mensagemRecebida.trim().split(Regex("\\s+"))
        val operacoes = listOf("some", "subtraia", "multiplique", "divida")

        if (partes.size == 3 && operacoes.contains(partes[0].lowercase())) {
            try {
                val a = partes[1].toDouble()
                val b = partes[2].toDouble()
                tvResposta.text = robo.responda(partes[0], a, b) // Chama a função matemática
            } catch (e: Exception) {
                tvResposta.text = robo.responda(mensagemRecebida) // Se der erro, trata como texto
            }
        } else {
            tvResposta.text = robo.responda(mensagemRecebida) // Processa como texto normal
        }
    }
}