package com.example.contactvault

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.ViewModelProvider
import com.example.contactvault.data.database.ContactDatabase
import com.example.contactvault.repository.ContactRepository
import com.example.contactvault.ui.theme.ContactVaultTheme
import com.example.contactvault.viewmodel.ContactViewModel
import com.example.contactvault.viewmodel.ContactViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = ContactDatabase.getInstance(applicationContext)
        val repository = ContactRepository(db.contactDao())
        val factory = ContactViewModelFactory(repository)
        val viewModel = ViewModelProvider(this, factory)[ContactViewModel::class.java]

        setContent {
            ContactVaultTheme {
                ContactsScreen(viewModel = viewModel)
            }
        }
    }
}
