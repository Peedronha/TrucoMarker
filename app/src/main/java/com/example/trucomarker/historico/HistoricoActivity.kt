package com.example.trucomarker.historico

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.trucomarker.databinding.ActivityHistoricoBinding

class HistoricoActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHistoricoBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHistoricoBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val nome1 = intent.getStringExtra("EXTRA_NOME_J1") ?: "Jogador 1"
        val nome2 = intent.getStringExtra("EXTRA_NOME_J2") ?: "Jogador 2"
        val vitorias1 = intent.getIntExtra("EXTRA_VITORIAS_J1", 0)
        val vitorias2 = intent.getIntExtra("EXTRA_VITORIAS_J2", 0)

        binding.tvHistoricoJ1.text = "$nome1: $vitorias1"
        binding.tvHistoricoJ2.text = "$nome2: $vitorias2"

        binding.btnVoltarHistorico.setOnClickListener {
            finish()
        }
    }
}
