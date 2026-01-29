package com.example.contactsapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.contactsapp.data.entity.Contact
import com.example.contactsapp.repository.ContactRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class ContactViewModel(private val repository: ContactRepository) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    val contacts: StateFlow<List<Contact>> = _searchQuery
        .debounce(250)
        .distinctUntilChanged()
        .flatMapLatest { query ->
            if (query.isBlank()) repository.getAllContacts()
            else repository.searchContacts(query.trim())
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun setSearchQuery(value: String) { _searchQuery.value = value }

    fun insert(firstName: String, lastName: String, phone: String, email: String) {
        viewModelScope.launch {
            repository.insert(Contact(firstName = firstName, lastName = lastName, phone = phone, email = email))
        }
    }

    fun update(contact: Contact) { viewModelScope.launch { repository.update(contact) } }
    fun delete(contact: Contact) { viewModelScope.launch { repository.delete(contact) } }
}