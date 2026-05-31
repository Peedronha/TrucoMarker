package com.example.trucomarker

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.trucomarker.historico.HistoricoActivity
import com.example.trucomarker.nomes.NomesActivity

class MainActivity : AppCompatActivity() {

    private var pontosJ1 = 0
    private var pontosJ2 = 0
    private var vitoriasJ1 = 0
    private var vitoriasJ2 = 0

    private var nomeJ1 = "Jogador 1"
    private var nomeJ2 = "Jogador 2"

    private lateinit var tvNomeJ1: TextView
    private lateinit var tvNomeJ2: TextView
    private lateinit var tvPontosJ1: TextView
    private lateinit var tvPontosJ2: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        tvNomeJ1 = findViewById(R.id.tv_nome_jogador1)
        tvNomeJ2 = findViewById(R.id.tv_nome_jogador2)
        tvPontosJ1 = findViewById(R.id.tvScoreTeam1)
        tvPontosJ2 = findViewById(R.id.tvScoreTeam2)

        setupListenersPontuacao()
        setupListenersControle()
        atualizarInterface()
    }

    private fun setupListenersPontuacao() {
        // Vinculação dos botões do Jogador 1 (-1, +1, +3, +6, +9, +12)
        findViewById<Button>(R.id.btnMinus1Team1).setOnClickListener {
            if (pontosJ1 > 0) {
                pontosJ1--
                atualizarInterface()
            }
        }

        findViewById<Button>(R.id.btnPlus1Team1).setOnClickListener { adicionarPontos(1, 1) }
        findViewById<Button>(R.id.btnPlus3Team1).setOnClickListener { adicionarPontos(1, 3) }
        findViewById<Button>(R.id.btnPlus6Team1).setOnClickListener { adicionarPontos(1, 6) }
        findViewById<Button>(R.id.btnPlus9Team1).setOnClickListener { adicionarPontos(1, 9) }
        findViewById<Button>(R.id.btnPlus12Team1).setOnClickListener { adicionarPontos(1, 12) }

        // Vinculação dos botões do Jogador 2 (-1, +1, +3, +6, +9, +12)
        findViewById<Button>(R.id.btnMinus1Team2).setOnClickListener {
            if (pontosJ2 > 0) {
                pontosJ2--
                atualizarInterface()
            }
        }
        findViewById<Button>(R.id.btnPlus1Team2).setOnClickListener { adicionarPontos(2, 1) }
        findViewById<Button>(R.id.btnPlus3Team2).setOnClickListener { adicionarPontos(2, 3) }
        findViewById<Button>(R.id.btnPlus6Team2).setOnClickListener { adicionarPontos(2, 6) }
        findViewById<Button>(R.id.btnPlus9Team2).setOnClickListener { adicionarPontos(2, 9) }
        findViewById<Button>(R.id.btnPlus12Team2).setOnClickListener { adicionarPontos(2, 12) }
    }

    private fun setupListenersControle() {
        findViewById<Button>(R.id.btnReset).setOnClickListener {
            pontosJ1 = 0
            pontosJ2 = 0
            vitoriasJ1 = 0
            vitoriasJ2 = 0
            atualizarInterface()
            Toast.makeText(this, getString(R.string.marker_reset_toast), Toast.LENGTH_SHORT).show()
        }

        findViewById<Button>(R.id.btnHistorico).setOnClickListener {
            val intent = Intent(this, HistoricoActivity::class.java).apply {
                putExtra("EXTRA_NOME_J1", nomeJ1)
                putExtra("EXTRA_NOME_J2", nomeJ2)
                putExtra("EXTRA_VITORIAS_J1", vitoriasJ1)
                putExtra("EXTRA_VITORIAS_J2", vitoriasJ2)
            }
            startActivity(intent)
        }

        findViewById<Button>(R.id.btnNomes).setOnClickListener {
            val intent = Intent(this, NomesActivity::class.java).apply {
                putExtra("EXTRA_ATUAL_J1", nomeJ1)
                putExtra("EXTRA_ATUAL_J2", nomeJ2)
            }
            nomesResultLauncher.launch(intent)
        }
    }

    private fun adicionarPontos(jogador: Int, pontos: Int) {
        if (jogador == 1) {
            pontosJ1 += pontos
            atualizarInterface()
            if (pontosJ1 >= 12) {
                vitoriasJ1++
                exibirDialogVitoria(nomeJ1)
            }
        } else {
            pontosJ2 += pontos
            atualizarInterface()
            if (pontosJ2 >= 12) {
                vitoriasJ2++
                exibirDialogVitoria(nomeJ2)
            }
        }
    }

    private fun exibirDialogVitoria(nomeGanhador: String) {
        AlertDialog.Builder(this).apply {
            setTitle(getString(R.string.dialog_title))
            setMessage(getString(R.string.dialog_message, nomeGanhador))
            setCancelable(false)
            setPositiveButton(android.R.string.ok) { dialog, _ ->
                pontosJ1 = 0
                pontosJ2 = 0
                atualizarInterface()
                dialog.dismiss()
            }
            show()
        }
    }

    private val nomesResultLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val data = result.data
            nomeJ1 = data?.getStringExtra("RESULT_NOME_J1") ?: "Jogador 1"
            nomeJ2 = data?.getStringExtra("RESULT_NOME_J2") ?: "Jogador 2"
            atualizarInterface()
        }
    }

    private fun atualizarInterface() {
        tvPontosJ1.text = pontosJ1.toString()
        tvPontosJ2.text = pontosJ2.toString()
        tvNomeJ1.text = "$nomeJ1: "
        tvNomeJ2.text = "$nomeJ2: "
    }
}