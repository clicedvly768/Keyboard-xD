package io.pyaltonteam.keyboard_xd

import MyKeyboardLayout
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import io.pyaltonteam.keyboard_xd.ui.theme.KeyboardxDTheme
import android.inputmethodservice.InputMethodService
import android.view.View
import androidx.compose.ui.platform.ComposeView
import androidx.lifecycle.findViewTreeLifecycleOwner
import androidx.lifecycle.findViewTreeViewModelStoreOwner
import androidx.lifecycle.setViewTreeLifecycleOwner
import androidx.lifecycle.setViewTreeViewModelStoreOwner
import androidx.savedstate.findViewTreeSavedStateRegistryOwner
import androidx.savedstate.setViewTreeSavedStateRegistryOwner

class MyInputMethodService : InputMethodService() {

    override fun onCreateInputView(): View {
        val composeView = ComposeView(this).apply {
            val window = this@MyInputMethodService.window?.window
            val decorView = window?.decorView
            if (decorView != null) {
                setViewTreeLifecycleOwner(decorView.findViewTreeLifecycleOwner())
                setViewTreeViewModelStoreOwner(decorView.findViewTreeViewModelStoreOwner())
                setViewTreeSavedStateRegistryOwner(decorView.findViewTreeSavedStateRegistryOwner())
            }

            setContent {
                MyKeyboardLayout(onKeyPress = { text ->
                    handleText(text)
                })
            }
        }
        return composeView
    }

    private fun handleText(text: String) {
        val ic = currentInputConnection ?: return

        when (text) {
            "DELETE" -> {
                ic.deleteSurroundingText(1, 0)
            }
            "SPACE" -> {
                ic.commitText(" ", 1)
            }
            else -> {
                ic.commitText(text, 1)
            }
        }
    }
}