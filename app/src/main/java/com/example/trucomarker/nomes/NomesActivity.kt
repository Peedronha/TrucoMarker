package com.example.trucomarker.nomes

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.trucomarker.databinding.ActivityNomesBinding

class NomesActivity : AppCompatActivity() {

    private lateinit var binding: ActivityNomesBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNomesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.etNomeJ1.setText(intent.getStringExtra("EXTRA_ATUAL_J1"))
        binding.etNomeJ2.setText(intent.getStringExtra("EXTRA_ATUAL_J2"))

        binding.btnConfirmarNomes.setOnClickListener {
            val nome1 = binding.etNomeJ1.text.toString().trim()
            val nome2 = binding.etNomeJ2.text.toString().trim()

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
