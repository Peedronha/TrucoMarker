package com.example.trucomarker.historico

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.trucomarker.R

class HistoricoActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_historico)

        val nome1 = intent.getStringExtra("EXTRA_NOME_J1") ?: "Jogador 1"
        val nome2 = intent.getStringExtra("EXTRA_NOME_J2") ?: "Jogador 2"
        val vitorias1 = intent.getIntExtra("EXTRA_VITORIAS_J1", 0)
        val vitorias2 = intent.getIntExtra("EXTRA_VITORIAS_J2", 0)

        val tvHistoricoJ1 = findViewById<TextView>(R.id.tvHistoricoJ1)
        val tvHistoricoJ2 = findViewById<TextView>(R.id.tvHistoricoJ2)
        val btnVoltar = findViewById<Button>(R.id.btnVoltarHistorico)

        tvHistoricoJ1.text = "$nome1: $vitorias1"
        tvHistoricoJ2.text = "$nome2: $vitorias2"

        btnVoltar.setOnClickListener {
            finish()
        }
    }
}