package com.example.trucomarker.logic

import androidx.test.espresso.Espresso.onView
import androidx.test.espresso.action.ViewActions.click
import androidx.test.espresso.assertion.ViewAssertions.matches
import androidx.test.espresso.matcher.ViewMatchers.*
import androidx.test.ext.junit.rules.ActivityScenarioRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.trucomarker.MainActivity
import com.example.trucomarker.R
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class MainActivityTest {

    @get:Rule
    val activityRule = ActivityScenarioRule(MainActivity::class.java)

    @Test
    fun incrementarPonto_DeveAtualizarPlacar() {
        // Clica no botão +3 do Jogador 1
        onView(withId(R.id.btnPlus3Team1)).perform(click())

        // Verifica se o texto do placar mudou para "3"
        onView(withId(R.id.tvScoreTeam1)).check(matches(withText("3")))
    }

    @Test
    fun chegarA12Pontos_DeveMostrarDialogDeVitoria() {
        // Clica no botão +12 do Jogador 2
        onView(withId(R.id.btnPlus12Team2)).perform(click())

        // Verifica se o diálogo de vitória apareceu
        onView(withText(R.string.dialog_title)).check(matches(isDisplayed()))

        // Clica no OK do diálogo (usando o ID padrão do Android para o botão positivo)
        onView(withText(android.R.string.ok)).perform(click())

        // Verifica se o placar resetou após o OK
        onView(withId(R.id.tvScoreTeam2)).check(matches(withText("0")))
    }

    @Test
    fun clicarEmReset_DeveMostrarDialogDeConfirmacao() {
        onView(withId(R.id.btnReset)).perform(click())

        // Verifica se o texto de confirmação do reset aparece
        onView(withText("Reiniciar Tudo?")).check(matches(isDisplayed()))
    }
}