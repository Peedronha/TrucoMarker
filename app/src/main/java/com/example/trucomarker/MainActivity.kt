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
import com.example.trucomarker.logic.TrucoLogic
import com.example.trucomarker.nomes.NomesActivity

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var sharedPreferences: SharedPreferences
    
    private val logic = TrucoLogic()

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
            logic.pontosJ1 = savedInstanceState.getInt("PONTOS_J1")
            logic.pontosJ2 = savedInstanceState.getInt("PONTOS_J2")
        }

        setupListeners()
        atualizarInterface()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt("PONTOS_J1", logic.pontosJ1)
        outState.putInt("PONTOS_J2", logic.pontosJ2)
    }

    private fun setupListeners() {
        // Pontuação Jogador 1
        binding.btnPlus1Team1.setOnClickListener { adicionarPontos(1, 1) }
        binding.btnPlus3Team1.setOnClickListener { adicionarPontos(1, 3) }
        binding.btnPlus6Team1.setOnClickListener { adicionarPontos(1, 6) }
        binding.btnPlus9Team1.setOnClickListener { adicionarPontos(1, 9) }
        binding.btnPlus12Team1.setOnClickListener { adicionarPontos(1, 12) }
        binding.btnMinus1Team1.setOnClickListener {
            logic.decrementarPonto(1)
            atualizarInterface()
        }

        // Pontuação Jogador 2
        binding.btnPlus1Team2.setOnClickListener { adicionarPontos(2, 1) }
        binding.btnPlus3Team2.setOnClickListener { adicionarPontos(2, 3) }
        binding.btnPlus6Team2.setOnClickListener { adicionarPontos(2, 6) }
        binding.btnPlus9Team2.setOnClickListener { adicionarPontos(2, 9) }
        binding.btnPlus12Team2.setOnClickListener { adicionarPontos(2, 12) }
        binding.btnMinus1Team2.setOnClickListener {
            logic.decrementarPonto(2)
            atualizarInterface()
        }

        binding.btnReset.setOnClickListener { confirmarReset() }

        binding.btnHistorico.setOnClickListener {
            val intent = Intent(this, HistoricoActivity::class.java).apply {
                putExtra("EXTRA_NOME_J1", nomeJ1)
                putExtra("EXTRA_NOME_J2", nomeJ2)
                putExtra("EXTRA_VITORIAS_J1", logic.vitoriasJ1)
                putExtra("EXTRA_VITORIAS_J2", logic.vitoriasJ2)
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
        val ganhou = logic.adicionarPontos(jogador, pontos)
        if (ganhou) {
            salvarDados()
            val nomeGanhador = if (jogador == 1) nomeJ1 else nomeJ2
            exibirDialogVitoria(nomeGanhador)
        }
        atualizarInterface()
    }

    private fun exibirDialogVitoria(nomeGanhador: String) {
        AlertDialog.Builder(this).apply {
            setTitle(getString(R.string.dialog_title))
            setMessage(getString(R.string.dialog_message, nomeGanhador))
            setCancelable(false)
            setPositiveButton(android.R.string.ok) { dialog, _ ->
                logic.resetPartida()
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
            setPositiveButton("Sim") { _, _ -> resetTotal() }
            setNegativeButton("Não", null)
            show()
        }
    }

    private fun resetTotal() {
        logic.resetTotal()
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
        binding.tvScoreTeam1.text = logic.pontosJ1.toString()
        binding.tvScoreTeam2.text = logic.pontosJ2.toString()
        binding.tvNomeJogador1.text = "$nomeJ1: "
        binding.tvNomeJogador2.text = "$nomeJ2: "
    }

    private fun salvarDados() {
        sharedPreferences.edit().apply {
            putString("NOME_J1", nomeJ1)
            putString("NOME_J2", nomeJ2)
            putInt("VITORIAS_J1", logic.vitoriasJ1)
            putInt("VITORIAS_J2", logic.vitoriasJ2)
            apply()
        }
    }

    private fun carregarDados() {
        nomeJ1 = sharedPreferences.getString("NOME_J1", "Jogador 1") ?: "Jogador 1"
        nomeJ2 = sharedPreferences.getString("NOME_J2", "Jogador 2") ?: "Jogador 2"
        logic.vitoriasJ1 = sharedPreferences.getInt("VITORIAS_J1", 0)
        logic.vitoriasJ2 = sharedPreferences.getInt("VITORIAS_J2", 0)
    }
}
