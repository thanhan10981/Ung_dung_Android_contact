package com.example.myapplication.domain.usecase.contact

import com.example.myapplication.domain.model.Contact
import com.example.myapplication.domain.repository.ContactRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetContactsUseCase @Inject constructor(private val repository: ContactRepository) {
    suspend operator fun invoke(): Flow<List<Contact>> = repository.getContacts()
}