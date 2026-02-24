package com.example.tagbrowserscreen

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.tagbrowserscreen.ui.theme.TagBrowserScreenTheme
import androidx.compose.ui.graphics.Color

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                TagBrowserScreen()
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)

@Composable
fun TagBrowserScreen() {

    val allTags = listOf(
        "Math", "CS", "AI", "ML",
        "Finance", "Design", "Physics",
        "Biology", "Art", "History",
        "Robotics", "Data"
    )

    var selectedTags by remember { mutableStateOf(setOf<String>()) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp)
    ) {

        // App Title (instead of TopAppBar)
        Text(
            text = "Tag Browser",
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = "All Tags",
            style = MaterialTheme.typography.titleLarge
        )

        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            allTags.forEach { tag ->

                FilterChip(
                    selected = selectedTags.contains(tag),
                    onClick = {
                        selectedTags =
                            if (selectedTags.contains(tag)) {
                                selectedTags - tag
                            } else {
                                selectedTags + tag
                            }
                    },
                    label = { Text(tag) }
                )
            }
        }

        Divider()

        Text(
            text = "Selected Tags",
            style = MaterialTheme.typography.titleMedium
        )

        FlowColumn(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(max = 150.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            selectedTags.forEach { tag ->
                AssistChip(
                    onClick = { },
                    label = { Text(tag) }
                )
            }
        }

        //Clear Button
        Button(
            onClick = { selectedTags = emptySet() },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(-0x964c),
                contentColor = Color.White
            )
        ) {
            Text("Clear tags")
        }

        //counter
        ElevatedCard(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "Selected Count: ${selectedTags.size}",
                modifier = Modifier.padding(16.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    TagBrowserScreenTheme {
        TagBrowserScreen()
    }
}