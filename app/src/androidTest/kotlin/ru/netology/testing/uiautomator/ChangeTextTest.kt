package ru.netology.testing.uiautomator

import android.content.Context
import android.content.Intent
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import androidx.test.uiautomator.By
import androidx.test.uiautomator.UiDevice
import androidx.test.uiautomator.UiObject2
import androidx.test.uiautomator.Until
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

private const val MODEL_PACKAGE = "ru.netology.testing.uiautomator"
private const val TIMEOUT = 5000L

@RunWith(AndroidJUnit4::class)
class ChangeTextTest {
    private lateinit var device: UiDevice

    @Before
    fun beforeEachTest() {
        device = UiDevice.getInstance(InstrumentationRegistry.getInstrumentation())
        val context = ApplicationProvider.getApplicationContext<Context>()
        val intent = Intent(context, MainActivity::class.java).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
        }
        context.startActivity(intent)
        view("userInput")
    }

    private fun view(id: String): UiObject2 =
        device.wait(Until.findObject(By.res(MODEL_PACKAGE, id)), TIMEOUT)
            ?: throw AssertionError("Элемент $id не появился за $TIMEOUT мс")

    @Test
    fun testChangeText() {
        val message = "Netology"
        view("userInput").text = message
        view("buttonChange").click()
        device.waitForIdle()
        assertEquals(message, view("textToBeChanged").text)
    }

    @Test
    fun testBlankInputKeepsText() {
        val original = view("textToBeChanged").text
        for (input in listOf("", "   ")) {
            view("userInput").text = input
            view("buttonChange").click()
            device.waitForIdle()
            assertEquals("Длина ввода = ${input.length}", original, view("textToBeChanged").text)
        }
    }

    @Test
    fun testOpenTextInNewActivity() {
        val message = "Android UI Automator"
        view("userInput").text = message
        view("buttonActivity").click()
        // Этот TextView есть только в разметке ShowTextActivity.
        val result = view("text")
        assertEquals(message, result.text)
    }
}
