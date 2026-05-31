package com.example.trucomarker.nomes

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.example.trucomarker.R

class NomesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_nomes)

        val etNomeJ1 = findViewById<EditText>(R.id.etNomeJ1)
        val etNomeJ2 = findViewById<EditText>(R.id.etNomeJ2)
        val btnConfirmar = findViewById<Button>(R.id.btnConfirmarNomes)

        etNomeJ1.setText(intent.getStringExtra("EXTRA_ATUAL_J1"))
        etNomeJ2.setText(intent.getStringExtra("EXTRA_ATUAL_J2"))

        btnConfirmar.setOnClickListener {
            val nome1 = etNomeJ1.text.toString().trim()
            val nome2 = etNomeJ2.text.toString().trim()

            val resultadoJ1 = if (nome1.isNotEmpty()) nome1 else "Jogador 1"
            val resultadoJ2 = if (nome2.isNotEmpty()) nome2 else "Jogador 2"

            val resultIntent = Intent().apply {
                putExtra("RESULT_NOME_J1", resultadoJ1)
                putExtra("RESULT_NOME_J2", resultadoJ2)
            }

            setResult(RESULT_OK, resultIntent)
            finish()
        }
    }
}