package com.example.baseproject.ui.screens.index

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import org.junit.Rule
import org.junit.Test

class IndexScreenTest {

    @get:Rule
    val composeRule = createComposeRule()

    @Test
    fun muestraTituloPrincipal() {
        composeRule.setContent {
            IndexScreen(onLoginClick = {})
        }

        composeRule.onNodeWithText("¡Bienvenido a Pet Society!").assertExists()
    }

    @Test
    fun botonContinuarFunciona() {
        var clicked = false

        composeRule.setContent {
            IndexScreen(onLoginClick = { clicked = true })
        }

        composeRule.onNodeWithText("¡Regístrate y comienza!").performClick()

        assert(clicked)
    }
}
