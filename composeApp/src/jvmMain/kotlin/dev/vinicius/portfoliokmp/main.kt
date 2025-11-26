package dev.vinicius.portfoliokmp

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "PortfolioKMP",
    ) {
        App()
    }
}