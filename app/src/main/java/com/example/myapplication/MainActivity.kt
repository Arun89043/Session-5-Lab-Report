package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapplication.ui.theme.MyApplicationTheme

data class Contact(
    val name: String,
    val phone: String,
    val email: String?,
    val favorite: Boolean = false
)

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            MyApplicationTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->

                    ContactManagerScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun ContactManagerScreen(
    modifier: Modifier = Modifier
) {

    val contacts = listOf(
        Contact("Arun", "9876543210", "arun@gmail.com", true),
        Contact("Ravi", "9123456780", null, false),
        Contact("Priya", "9988776655", "priya@yahoo.com", true),
        Contact("Sneha", "9011223344", null, false),
        Contact("Kiran", "9090909090", "kiran@gmail.com", false)
    )

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        item {
            Text(
                text = "Contact Manager",
                style = MaterialTheme.typography.headlineMedium
            )
        }

        items(contacts) { contact ->
            ContactCard(contact)
        }
    }
}

@Composable
fun ContactCard(contact: Contact) {

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {

        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = "Name: ${contact.name}"
            )

            Text(
                text = "Phone: ${contact.phone}"
            )

            Text(
                text = "Email: ${contact.email ?: "No Email"}"
            )

            Text(
                text = "Favorite: ${if (contact.favorite) "Yes" else "No"}"
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewScreen() {
    MyApplicationTheme {
        ContactManagerScreen()
    }
}