package com.example.contactvault.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.contactvault.data.entity.Contact
import com.example.contactvault.repository.ContactRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class ContactViewModel(
    private val repository: ContactRepository
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val allContacts: StateFlow<List<Contact>> =
        repository.getAllContacts()
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val searchedContacts: StateFlow<List<Contact>> =
        _searchQuery
            .debounce(250)
            .distinctUntilChanged()
            .flatMapLatest { query ->
                if (query.isBlank()) {
                    repository.getAllContacts()
                } else {
                    repository.searchContacts(query.trim())
                }
            }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val contacts: StateFlow<List<Contact>> = searchedContacts

    fun setSearchQuery(value: String) {
        _searchQuery.value = value
    }

    fun insert(firstName: String, lastName: String, phone: String, email: String) {
        val contact = Contact(
            firstName = firstName.trim(),
            lastName = lastName.trim(),
            phone = phone.trim(),
            email = email.trim()
        )
        viewModelScope.launch {
            repository.insert(contact)
        }
    }

    fun update(contact: Contact) {
        viewModelScope.launch {
            repository.update(contact)
        }
    }

    fun delete(contact: Contact) {
        viewModelScope.launch {
            repository.delete(contact)
        }
    }
}
