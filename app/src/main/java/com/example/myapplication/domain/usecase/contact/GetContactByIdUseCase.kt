package com.example.myapplication.domain.usecase.contact

import com.example.myapplication.domain.repository.ContactRepository
import javax.inject.Inject

class GetContactByIdUseCase @Inject constructor(private val repository: ContactRepository) {
    suspend operator fun invoke(id: Long) = repository.getContactById(id)
}