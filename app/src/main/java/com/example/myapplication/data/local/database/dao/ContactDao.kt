package com.example.myapplication.data.local.database.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Query
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Update
import com.example.myapplication.data.local.database.entity.ContactEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ContactDao {

    @Query("""SELECT * FROM contact ORDER BY name ASC""")
    fun getAllContacts(): Flow<List<ContactEntity>>

    @Query("""SELECT * FROM contact WHERE id = :id""")
    fun getContactById(id: Long): Flow<ContactEntity?>

    @Query("""
        SELECT * FROM contact
        WHERE name LIKE '%' || :query || '%'
            OR phone_number LIKE '%' || :query || '%'
            OR email LIKE '%' || :query || '%'
            OR address LIKE '%' || :query || '%'
    """)
    fun searchContacts(query: String): Flow<List<ContactEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertContact(contact: ContactEntity): Long

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAll(contacts: List<ContactEntity>)

    @Update
    suspend fun updateContact(contact: ContactEntity): Int

    @Update
    suspend fun updateAll(contacts: List<ContactEntity>)

    @Query("""DELETE FROM contact WHERE id IN (:ids)""")
    fun deleteContact(ids: List<Long>): Int

    @Delete
    suspend fun deleteAll(contacts: List<ContactEntity>)

    @Query("""SELECT * FROM contact""")
    suspend fun getAllContactsAsList(): List<ContactEntity>

    @Query("""SELECT * FROM contact WHERE phone_number = :phoneNumber LIMIT 1""")
    suspend fun getContactByPhoneNumber(phoneNumber: String): ContactEntity?
}