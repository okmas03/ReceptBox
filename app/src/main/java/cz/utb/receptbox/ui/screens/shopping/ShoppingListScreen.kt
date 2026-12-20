package cz.utb.receptbox.ui.screens.shopping

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import cz.utb.receptbox.ui.components.PlaceholderContent
import cz.utb.receptbox.ui.components.ScreenHeader
import cz.utb.receptbox.ui.theme.ReceptBoxTheme

@Composable
fun ShoppingListScreen(modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize()) {
        ScreenHeader(title = "Nákupní seznam")
        PlaceholderContent("TODO: položky k nákupu")
    }
}

@Preview(showBackground = true)
@Composable
private fun ShoppingListScreenPreview() {
    ReceptBoxTheme { ShoppingListScreen() }
}