package com.example.quiz

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.RadioGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class Pergunta2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pergunta2)

        // Recuperando o que foi acumulado na Pergunta 1
        val scoreB = intent.getIntExtra("scoreBatman", 0)
        val scoreA = intent.getIntExtra("scoreAranha", 0)
        val scoreD = intent.getIntExtra("scoreDeadpool", 0)

        val rgOpcoes = findViewById<RadioGroup>(R.id.rgOpcoes2)
        val btnProximo = findViewById<Button>(R.id.btnProximo2)

        btnProximo.setOnClickListener {
            val selectedId = rgOpcoes.checkedRadioButtonId

            if (selectedId != -1) {
                var totalB = scoreB
                var totalA = scoreA
                var totalD = scoreD

                // Somamos +1 apenas no herói correspondente à nova escolha
                when (selectedId) {
                    R.id.rbEstrategia -> totalB++
                    R.id.rbAgilidade -> totalA++
                    R.id.rbImprevisivel -> totalD++
                }

                val intent = Intent(this, Pergunta3::class.java)
                intent.putExtra("scoreBatman", totalB)
                intent.putExtra("scoreAranha", totalA)
                intent.putExtra("scoreDeadpool", totalD)
                startActivity(intent)
            } else {
                Toast.makeText(this, "Por favor, escolha uma opção", Toast.LENGTH_SHORT).show()
            }
        }
    }
}