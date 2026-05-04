package com.example.quiz

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class Pergunta1 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pergunta1)

        val rgOpcoes = findViewById<RadioGroup>(R.id.rgOpcoes)
        val btnProximo = findViewById<Button>(R.id.btnProximo)

        btnProximo.setOnClickListener {
            // Verifica qual ID foi selecionado no RadioGroup
            val selectedId = rgOpcoes.checkedRadioButtonId

            if (selectedId != -1) { // -1 significa que nada foi selecionado
                var b = 0
                var a = 0
                var d = 0

                // Identifica qual radio foi clicado para atribuir o ponto
                when (selectedId) {
                    R.id.rbBatman -> b = 1
                    R.id.rbAranha -> a = 1
                    R.id.rbDeadpool -> d = 1
                }

                val intent = Intent(this, Pergunta2::class.java)
                intent.putExtra("scoreBatman", b)
                intent.putExtra("scoreAranha", a)
                intent.putExtra("scoreDeadpool", d)
                startActivity(intent)
            } else {
                // Aviso caso o usuário não selecione nada
                Toast.makeText(this, "Selecione uma opção!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}