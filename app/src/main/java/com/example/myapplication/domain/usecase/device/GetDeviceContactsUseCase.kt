package com.example.myapplication.domain.usecase.device

import com.example.myapplication.domain.model.Contact
import com.example.myapplication.domain.repository.DeviceContactDataSource
import javax.inject.Inject

class GetDeviceContactsUseCase @Inject constructor(
    private val repository: DeviceContactDataSource
) {
    suspend operator fun invoke(): List<Contact> {
        return repository.getDeviceContacts()
    }
}