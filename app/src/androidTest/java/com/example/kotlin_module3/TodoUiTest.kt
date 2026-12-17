package com.example.kotlin_module3

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.isToggleable
import org.junit.Rule
import org.junit.Test

class TodoUiTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun allThreeTasksFromJsonAreDisplayed() {
        composeTestRule.onNodeWithText("№7").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithText("Купить молоко").assertIsDisplayed()
        composeTestRule.onNodeWithText("Позвонить маме").assertIsDisplayed()
        composeTestRule.onNodeWithText("Сделать ДЗ по Android").assertIsDisplayed()
    }

    @Test
    fun checkboxTogglesStatus() {
        composeTestRule.onNodeWithText("№7").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onAllNodes(hasClickAction() and isToggleable())[0].performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithText("Купить молоко").assertIsDisplayed()
    }

    @Test
    fun navigationListDetailList() {
        composeTestRule.onNodeWithText("№7").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithText("Купить молоко").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithText("2 литра, обезжиренное").assertIsDisplayed()
        composeTestRule.onNodeWithText("Назад").performClick()
        composeTestRule.waitForIdle()
        composeTestRule.waitUntil(timeoutMillis = 5000) {
            composeTestRule.onAllNodesWithText("Позвонить маме").fetchSemanticsNodes().isNotEmpty()
        }
        composeTestRule.onNodeWithText("Позвонить маме").assertIsDisplayed()
    }
}