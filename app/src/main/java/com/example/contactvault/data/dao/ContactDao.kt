package com.example.contactvault.data.dao

import androidx.room.*
import com.example.contactvault.data.entity.Contact
import kotlinx.coroutines.flow.Flow

@Dao
interface ContactDao {

    @Query("SELECT * FROM contacts ORDER BY firstName ASC, lastName ASC")
    fun getAllContacts(): Flow<List<Contact>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(contact: Contact)

    @Update
    suspend fun update(contact: Contact)

    @Delete
    suspend fun delete(contact: Contact)

    @Query("""
        SELECT * FROM contacts
        WHERE firstName LIKE '%' || :query || '%'
           OR lastName  LIKE '%' || :query || '%'
           OR phone     LIKE '%' || :query || '%'
        ORDER BY firstName ASC, lastName ASC
    """)
    fun searchContacts(query: String): Flow<List<Contact>>
}
