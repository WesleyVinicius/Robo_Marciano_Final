package com.example.robomarcianoapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etMensagem: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etMensagem = findViewById(R.id.etMensagem)
        val btnEnviar = findViewById<Button>(R.id.btnEnviar)

        btnEnviar.setOnClickListener {
            val mensagemDigitada = etMensagem.text.toString()

            // Intent serve para pular de uma tela para outra levando dados
            val intent = Intent(this, RespostaActivity::class.java)
            intent.putExtra("MENSAGEM", mensagemDigitada)
            startActivity(intent)
        }
    }

    // Função nativa do Android que roda toda vez que a tela volta a ficar visível
    override fun onResume() {
        super.onResume()
        // Isso garante que o campo estará limpo para a próxima pergunta
        if (::etMensagem.isInitialized) {
            etMensagem.text.clear()
        }
    }
}