package com.example.myapplication.domain.usecase.contact

import com.example.myapplication.domain.model.Contact
import com.example.myapplication.domain.repository.ContactRepository
import javax.inject.Inject

class UpdateContactUseCase @Inject constructor(private val repository: ContactRepository) {
    suspend operator fun invoke(contact: Contact) = repository.updateContact(contact)
}