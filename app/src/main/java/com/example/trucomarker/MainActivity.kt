package com.example.trucomarker

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private var scoreTeam1 = 0
    private var scoreTeam2 = 0

    private lateinit var tvScoreTeam1: TextView
    private lateinit var tvScoreTeam2: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        tvScoreTeam1 = findViewById(R.id.tvScoreTeam1)
        tvScoreTeam2 = findViewById(R.id.tvScoreTeam2)

        setupButtons()
    }

    private fun setupButtons() {
        // Team 1 (Nós)
        findViewById<Button>(R.id.btnPlus1Team1).setOnClickListener { updateScoreTeam1(1) }
        findViewById<Button>(R.id.btnPlus3Team1).setOnClickListener { updateScoreTeam1(3) }
        findViewById<Button>(R.id.btnMinus1Team1).setOnClickListener { updateScoreTeam1(-1) }

        // Team 2 (Eles)
        findViewById<Button>(R.id.btnPlus1Team2).setOnClickListener { updateScoreTeam2(1) }
        findViewById<Button>(R.id.btnPlus3Team2).setOnClickListener { updateScoreTeam2(3) }
        findViewById<Button>(R.id.btnMinus1Team2).setOnClickListener { updateScoreTeam2(-1) }

        // Reset
        findViewById<Button>(R.id.btnReset).setOnClickListener {
            resetScores()
        }
    }

    private fun updateScoreTeam1(points: Int) {
        scoreTeam1 += points
        if (scoreTeam1 < 0) scoreTeam1 = 0
        if (scoreTeam1 >= 12) {
            scoreTeam1 = 12
            Toast.makeText(this, getString(R.string.we_won), Toast.LENGTH_LONG).show()
        }
        updateUI()
    }

    private fun updateScoreTeam2(points: Int) {
        scoreTeam2 += points
        if (scoreTeam2 < 0) scoreTeam2 = 0
        if (scoreTeam2 >= 12) {
            scoreTeam2 = 12
            Toast.makeText(this, getString(R.string.they_won), Toast.LENGTH_LONG).show()
        }
        updateUI()
    }

    private fun resetScores() {
        scoreTeam1 = 0
        scoreTeam2 = 0
        updateUI()
        Toast.makeText(this, getString(R.string.marker_reset), Toast.LENGTH_SHORT).show()
    }

    private fun updateUI() {
        tvScoreTeam1.text = scoreTeam1.toString()
        tvScoreTeam2.text = scoreTeam2.toString()
    }
}
