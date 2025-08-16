package com.example.generatedapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.generatedapp.ui.theme.GeneratedAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GeneratedAppTheme {
                // A surface container using the 'background' color from the theme
                // Add your main app content here.  This is a placeholder.
                //  Replace this with your actual calculator UI
                // Consider using a state hoisting pattern to manage app state effectively.
                // For example, use a ViewModel to hold the current calculation state,
                // and Compose functions to update the UI based on that state.

                // Example of a simple text display:
                Greeting("Kids Calculator MVP")
            }
        }
    }
}

@Composable
fun Greeting(name: String) {
    GeneratedAppTheme {
        // Consider using a more child-friendly font.
        androidx.compose.material.Text(text = "Hello $name!")
    }
}