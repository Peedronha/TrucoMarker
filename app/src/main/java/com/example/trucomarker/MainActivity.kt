package com.example.trucomarker

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.trucomarker.databinding.ActivityMainBinding
import com.example.trucomarker.historico.HistoricoActivity
import com.example.trucomarker.nomes.NomesActivity

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var sharedPreferences: SharedPreferences

    private var pontosJ1 = 0
    private var pontosJ2 = 0
    private var vitoriasJ1 = 0
    private var vitoriasJ2 = 0

    private var nomeJ1 = "Jogador 1"
    private var nomeJ2 = "Jogador 2"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        sharedPreferences = getSharedPreferences("TrucoPrefs", Context.MODE_PRIVATE)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        carregarDados()

        if (savedInstanceState != null) {
            pontosJ1 = savedInstanceState.getInt("PONTOS_J1")
            pontosJ2 = savedInstanceState.getInt("PONTOS_J2")
        }

        setupListeners()
        atualizarInterface()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt("PONTOS_J1", pontosJ1)
        outState.putInt("PONTOS_J2", pontosJ2)
    }

    private fun setupListeners() {
        // Pontuação Jogador 1
        binding.btnPlus1Team1.setOnClickListener { adicionarPontos(1, 1) }
        binding.btnPlus3Team1.setOnClickListener { adicionarPontos(1, 3) }
        binding.btnPlus6Team1.setOnClickListener { adicionarPontos(1, 6) }
        binding.btnPlus9Team1.setOnClickListener { adicionarPontos(1, 9) }
        binding.btnPlus12Team1.setOnClickListener { adicionarPontos(1, 12) }
        binding.btnMinus1Team1.setOnClickListener {
            if (pontosJ1 > 0) {
                pontosJ1--
                atualizarInterface()
            }
        }

        // Pontuação Jogador 2
        binding.btnPlus1Team2.setOnClickListener { adicionarPontos(2, 1) }
        binding.btnPlus3Team2.setOnClickListener { adicionarPontos(2, 3) }
        binding.btnPlus6Team2.setOnClickListener { adicionarPontos(2, 6) }
        binding.btnPlus9Team2.setOnClickListener { adicionarPontos(2, 9) }
        binding.btnPlus12Team2.setOnClickListener { adicionarPontos(2, 12) }
        binding.btnMinus1Team2.setOnClickListener {
            if (pontosJ2 > 0) {
                pontosJ2--
                atualizarInterface()
            }
        }

        // Controles
        binding.btnReset.setOnClickListener {
            confirmarReset()
        }

        binding.btnHistorico.setOnClickListener {
            val intent = Intent(this, HistoricoActivity::class.java).apply {
                putExtra("EXTRA_NOME_J1", nomeJ1)
                putExtra("EXTRA_NOME_J2", nomeJ2)
                putExtra("EXTRA_VITORIAS_J1", vitoriasJ1)
                putExtra("EXTRA_VITORIAS_J2", vitoriasJ2)
            }
            startActivity(intent)
        }

        binding.btnNomes.setOnClickListener {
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
            if (pontosJ1 >= 12) {
                pontosJ1 = 12
                vitoriasJ1++
                salvarDados()
                exibirDialogVitoria(nomeJ1)
            }
        } else {
            pontosJ2 += pontos
            if (pontosJ2 >= 12) {
                pontosJ2 = 12
                vitoriasJ2++
                salvarDados()
                exibirDialogVitoria(nomeJ2)
            }
        }
        atualizarInterface()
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

    private fun confirmarReset() {
        AlertDialog.Builder(this).apply {
            setTitle("Reiniciar Tudo?")
            setMessage("Isso apagará os pontos, vitórias e nomes. Deseja continuar?")
            setPositiveButton("Sim") { _, _ ->
                resetTotal()
            }
            setNegativeButton("Não", null)
            show()
        }
    }

    private fun resetTotal() {
        pontosJ1 = 0
        pontosJ2 = 0
        vitoriasJ1 = 0
        vitoriasJ2 = 0
        nomeJ1 = "Jogador 1"
        nomeJ2 = "Jogador 2"
        salvarDados()
        atualizarInterface()
        Toast.makeText(this, getString(R.string.marker_reset_toast), Toast.LENGTH_SHORT).show()
    }

    private val nomesResultLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val data = result.data
            nomeJ1 = data?.getStringExtra("RESULT_NOME_J1") ?: "Jogador 1"
            nomeJ2 = data?.getStringExtra("RESULT_NOME_J2") ?: "Jogador 2"
            salvarDados()
            atualizarInterface()
        }
    }

    private fun atualizarInterface() {
        binding.tvScoreTeam1.text = pontosJ1.toString()
        binding.tvScoreTeam2.text = pontosJ2.toString()
        binding.tvNomeJogador1.text = "$nomeJ1: "
        binding.tvNomeJogador2.text = "$nomeJ2: "
    }

    private fun salvarDados() {
        val editor = sharedPreferences.edit()
        editor.putString("NOME_J1", nomeJ1)
        editor.putString("NOME_J2", nomeJ2)
        editor.putInt("VITORIAS_J1", vitoriasJ1)
        editor.putInt("VITORIAS_J2", vitoriasJ2)
        editor.apply()
    }

    private fun carregarDados() {
        nomeJ1 = sharedPreferences.getString("NOME_J1", "Jogador 1") ?: "Jogador 1"
        nomeJ2 = sharedPreferences.getString("NOME_J2", "Jogador 2") ?: "Jogador 2"
        vitoriasJ1 = sharedPreferences.getInt("VITORIAS_J1", 0)
        vitoriasJ2 = sharedPreferences.getInt("VITORIAS_J2", 0)
    }
}
