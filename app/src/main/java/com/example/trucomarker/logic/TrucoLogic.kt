package com.example.trucomarker.logic

class TrucoLogic(
    var pontosJ1: Int = 0,
    var pontosJ2: Int = 0,
    var vitoriasJ1: Int = 0,
    var vitoriasJ2: Int = 0
) {
    fun adicionarPontos(jogador: Int, pontos: Int): Boolean {
        var ganhou = false
        if (jogador == 1) {
            pontosJ1 += pontos
            if (pontosJ1 >= 12) {
                pontosJ1 = 12
                vitoriasJ1++
                ganhou = true
            }
        } else {
            pontosJ2 += pontos
            if (pontosJ2 >= 12) {
                pontosJ2 = 12
                vitoriasJ2++
                ganhou = true
            }
        }
        return ganhou
    }

    fun decrementarPonto(jogador: Int) {
        if (jogador == 1 && pontosJ1 > 0) pontosJ1--
        if (jogador == 2 && pontosJ2 > 0) pontosJ2--
    }

    fun resetPartida() {
        pontosJ1 = 0
        pontosJ2 = 0
    }

    fun resetTotal() {
        resetPartida()
        vitoriasJ1 = 0
        vitoriasJ2 = 0
    }
}