import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp


@Composable
fun MyKeyboardLayout(onKeyPress: (String) -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.Black)
    ) {
        Image(
            painterResource(id = R.drawable.photo123),
            "Keyboard background",
            Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )


        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(4.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            KeyboardRow(keys = listOf("`", "1", "2", "3", "4", "5", "6", "7", "8", "0", "-", "=", "Delete"), onKeyPress = onKeyPress)
            KeyboardRow(keys = listOf("Tab", "Q", "W", "E", "R", "T", "Y", "U", "I", "O", "P", "[", "]", "|"), onKeyPress = onKeyPress)
            KeyboardRow(keys = listOf("Caps", "A", "S", "D", "F", "G", "H", "J", "K", "L", ";", "'", "Enter"), onKeyPress = onKeyPress)
            KeyboardRow(keys = listOf("Shift", "Z", "X", "C", "V", "B", "N", "M", ",", ".", "/", "Shift"), onKeyPress = onKeyPress)
            KeyboardRow(keys = listOf("Ctrl", "Swap", "Alt", "Space", "Alt", "Fn", "Con", "Ctrl"), onKeyPress = onKeyPress)
        }
    }
}

@Composable
fun KeyboardRow(keys: List<String>, onKeyPress: (String) -> Unit) {
    TODO("Not yet implemented")
}