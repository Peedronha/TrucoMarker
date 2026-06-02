package com.example.trucomarker.logic

import org.junit.Assert.*
import org.junit.Before
import org.junit.Test

class TrucoLogicTest {

    private lateinit var logic: TrucoLogic

    @Before
    fun setup() {
        logic = TrucoLogic()
    }

    @Test
    fun `Deve iniciar com zero pontos e zero vitorias`() {
        assertEquals(0, logic.pontosJ1)
        assertEquals(0, logic.vitoriasJ1)
    }

    @Test
    fun `Deve somar pontos corretamente`() {
        logic.adicionarPontos(1, 3)
        assertEquals(3, logic.pontosJ1)
    }

    @Test
    fun `Nao deve ultrapassar 12 pontos e deve contabilizar vitoria`() {
        val ganhou = logic.adicionarPontos(1, 15)
        assertTrue(ganhou)
        assertEquals(12, logic.pontosJ1)
        assertEquals(1, logic.vitoriasJ1)
    }

    @Test
    fun `Nao deve permitir pontos negativos ao decrementar`() {
        logic.decrementarPonto(1)
        assertEquals(0, logic.pontosJ1)
    }

    @Test
    fun `Deve resetar apenas pontos da partida ao chamar resetPartida`() {
        logic.vitoriasJ1 = 5
        logic.pontosJ1 = 10
        logic.resetPartida()
        assertEquals(0, logic.pontosJ1)
        assertEquals(5, logic.vitoriasJ1)
    }
}