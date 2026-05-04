package com.example.quiz

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ActivityResultado : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resultado)

        // Pegando os totais finais
        val tB = intent.getIntExtra("totalB", 0)
        val tA = intent.getIntExtra("totalA", 0)
        val tD = intent.getIntExtra("totalD", 0)

        val tvNome = findViewById<TextView>(R.id.tvNomeHeroi)
        val ivFoto = findViewById<ImageView>(R.id.ivFotoHeroi)
        val btnReset = findViewById<Button>(R.id.btnRecomecar)

        // Lógica de Vencedor com Desempate
        // 1. Aranha tem prioridade absoluta
        if (tA >= tB && tA >= tD) {
            tvNome.text = "Homem-Aranha"
            ivFoto.setImageResource(R.drawable.foto_aranha)
        }
        // 2. Batman tem prioridade sobre Deadpool
        else if (tB >= tD) {
            tvNome.text = "Batman"
            ivFoto.setImageResource(R.drawable.foto_batman)
        }
        // 3. Sobra o Deadpool
        else {
            tvNome.text = "Deadpool"
            ivFoto.setImageResource(R.drawable.foto_deadpool)
        }

        btnReset.setOnClickListener {
            // Volta para a tela inicial limpando a pilha de atividades
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP
            startActivity(intent)
        }
    }
}