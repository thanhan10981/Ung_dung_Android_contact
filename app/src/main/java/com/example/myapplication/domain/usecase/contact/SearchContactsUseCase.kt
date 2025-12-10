package com.example.myapplication.domain.usecase.contact

import com.example.myapplication.domain.repository.ContactRepository
import javax.inject.Inject

class SearchContactsUseCase @Inject constructor(private val repository: ContactRepository) {
    suspend operator fun invoke(query: String) = repository.searchContacts(query)
}