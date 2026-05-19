package com.example.quiz

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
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

        val btnGithub = findViewById<Button>(R.id.btnGithub)

        btnGithub.setOnClickListener {
            // Substitua pelo link real do seu repositório
            val urlGithub = "https://github.com/GuilhermeVA/QuizHerois-MobileAC"

            // Cria a Intent implícita com a ação de visualizar (VIEW)
            val intentImplicita = Intent(Intent.ACTION_VIEW, Uri.parse(urlGithub))

            // Verifica se existe algum app capaz de responder a essa Intent antes de iniciar
            if (intentImplicita.resolveActivity(packageManager) != null) {
                startActivity(intentImplicita)
            } else {
                // Caso raro onde o dispositivo não tem nenhum navegador instalado
                Toast.makeText(this, "Nenhum navegador encontrado para abrir o link.", Toast.LENGTH_SHORT).show()
            }
        }

    }
}