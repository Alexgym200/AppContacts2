package com.example.contactsapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.ViewModelProvider
import com.example.contactsapp.data.database.ContactDatabase
import com.example.contactsapp.repository.ContactRepository
import com.example.contactsapp.viewmodel.ContactViewModel
import com.example.contactsapp.viewmodel.ContactViewModelFactory
// Προσοχή στο όνομα εδώ:
import com.example.contactsapp.ui.theme.ContactsappTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = ContactDatabase.getInstance(applicationContext)
        val repository = ContactRepository(db.contactDao())
        val factory = ContactViewModelFactory(repository)
        val viewModel = ViewModelProvider(this, factory)[ContactViewModel::class.java]

        setContent {
            // Χρησιμοποιούμε το ακριβές όνομα από το Theme.kt σου
            ContactsappTheme {
                ContactsScreen(viewModel = viewModel)
            }
        }
    }
}