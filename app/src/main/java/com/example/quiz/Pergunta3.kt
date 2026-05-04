package com.example.quiz

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.RadioGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class Pergunta3 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pergunta3)

        // Recuperando o acumulado das telas 1 e 2
        val scoreB = intent.getIntExtra("scoreBatman", 0)
        val scoreA = intent.getIntExtra("scoreAranha", 0)
        val scoreD = intent.getIntExtra("scoreDeadpool", 0)

        val rgOpcoes = findViewById<RadioGroup>(R.id.rgOpcoes3)
        val btnFinalizar = findViewById<Button>(R.id.btnFinalizar)

        btnFinalizar.setOnClickListener {
            val selectedId = rgOpcoes.checkedRadioButtonId

            if (selectedId != -1) {
                var totalB = scoreB
                var totalA = scoreA
                var totalD = scoreD

                // Soma a última escolha
                when (selectedId) {
                    R.id.rbVigilancia -> totalB++
                    R.id.rbRotina -> totalA++
                    R.id.rbFesta -> totalD++
                }

                // Envia para a Activity de Resultado
                val intent = Intent(this, ActivityResultado::class.java)
                intent.putExtra("totalB", totalB)
                intent.putExtra("totalA", totalA)
                intent.putExtra("totalD", totalD)
                startActivity(intent)
                finish() // Encerra a atividade para o usuário não voltar para a pergunta
            } else {
                Toast.makeText(this, "Escolha como termina o seu dia!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}