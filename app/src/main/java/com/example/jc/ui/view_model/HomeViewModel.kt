package com.example.jc.ui.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.jc.data.Contact
import com.example.jc.domain.ContactInteractor
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class HomeViewModel(private val contactInteractor: ContactInteractor): ViewModel() {

    private val _selectedContacts = MutableStateFlow<List<Contact>>(emptyList())
    val selectedContacts = _selectedContacts.asStateFlow()

    fun selectContacts() {
        viewModelScope.launch {
            contactInteractor.getContacts().collect { contactsList ->
                _selectedContacts.value = contactsList
            }
        }
    }

    fun selectContacts(ids: List<Long>) {
        viewModelScope.launch {
            contactInteractor.getContacts(ids).collect { contactsList ->
                _selectedContacts.value = contactsList
            }
        }
    }

    fun addContact(contact: Contact) {
        viewModelScope.launch {
            contactInteractor.insertContact(contact)
        }
    }

    fun updateContactFavoriteStatus(contactId: Long, isFavorite: Boolean){
        viewModelScope.launch {
            contactInteractor.updateContactFavoriteStatus(contactId, isFavorite)
        }
    }
}