package com.example.baseproject.ui.screens.login

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import org.junit.Rule
import org.junit.Test

class LoginScreenTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun loginScreen_muestraTitulo() {
        composeTestRule.setContent {
            LoginScreen(
                onBackClick = {},
                onRegisterClick = {}
            )
        }

        composeTestRule
            .onNodeWithText("Crea tu cuenta en Pet Society")
            .assertIsDisplayed()
    }

    @Test
    fun loginScreen_escribeEmailYPassword() {
        composeTestRule.setContent {
            LoginScreen(
                onBackClick = {},
                onRegisterClick = {}
            )
        }

        composeTestRule.onNodeWithTag("emailField").performTextInput("test@gmail.com")
        composeTestRule.onNodeWithTag("passwordField").performTextInput("123456")

        composeTestRule.onNodeWithTag("emailField").assertTextContains("test@gmail.com")
        composeTestRule.onNodeWithTag("passwordField").assertTextContains("123456")
    }
}
