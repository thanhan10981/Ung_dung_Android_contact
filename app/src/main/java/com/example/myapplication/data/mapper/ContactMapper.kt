package com.example.myapplication.data.mapper

import com.example.myapplication.data.local.database.entity.ContactEntity
import com.example.myapplication.domain.model.Contact

fun Contact.toEntity(): ContactEntity = ContactEntity(
    id = id,
    deviceId = deviceId,
    name = name,
    phoneNumber = phoneNumber,
    email = email,
    address = address,
    birthday = birthday,
    photoUri = photoUri,
    isFavorite = isFavorite,
    updatedAt = System.currentTimeMillis()
)

fun ContactEntity.toDomain(): Contact = Contact(
    id = id,
    deviceId = deviceId,
    name = name,
    phoneNumber = phoneNumber.orEmpty(),
    email = email,
    address = address,
    birthday = birthday,
    photoUri = photoUri,
    isFavorite = isFavorite
)
