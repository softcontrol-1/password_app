package com.sifre.yoneticisi.data.repository

import com.sifre.yoneticisi.data.dao.PasswordDao
import com.sifre.yoneticisi.data.model.PasswordEntry
import com.sifre.yoneticisi.util.EncryptionUtil
import kotlinx.coroutines.flow.Flow

class PasswordRepository(private val passwordDao: PasswordDao) {

    fun getAllPasswords(): Flow<List<PasswordEntry>> {
        return passwordDao.getAllPasswords()
    }

    fun searchPasswords(query: String): Flow<List<PasswordEntry>> {
        return passwordDao.searchPasswords(query)
    }

    fun getPasswordsByCategory(category: String): Flow<List<PasswordEntry>> {
        return passwordDao.getPasswordsByCategory(category)
    }

    fun getUniqueCategories(): Flow<List<String>> {
        return passwordDao.getUniqueCategories()
    }

    suspend fun addPassword(
        title: String,
        username: String,
        password: String,
        emoji1: String,
        emoji2: String,
        website: String = "",
        category: String = "Tümü",
        notes: String = ""
    ) {
        val encryptedPassword = EncryptionUtil.encrypt(password)
        val passwordEntry = PasswordEntry(
            title = title,
            username = username,
            encryptedPassword = encryptedPassword,
            emoji1 = emoji1,
            emoji2 = emoji2,
            website = website,
            category = category,
            notes = notes
        )
        passwordDao.insertPassword(passwordEntry)
    }

    suspend fun updatePassword(
        id: String,
        title: String,
        username: String,
        password: String,
        emoji1: String,
        emoji2: String,
        website: String = "",
        category: String = "Tümü",
        notes: String = ""
    ) {
        val encryptedPassword = EncryptionUtil.encrypt(password)
        val passwordEntry = PasswordEntry(
            id = id,
            title = title,
            username = username,
            encryptedPassword = encryptedPassword,
            emoji1 = emoji1,
            emoji2 = emoji2,
            website = website,
            category = category,
            notes = notes,
            updatedAt = System.currentTimeMillis()
        )
        passwordDao.updatePassword(passwordEntry)
    }

    suspend fun deletePassword(passwordEntry: PasswordEntry) {
        passwordDao.deletePassword(passwordEntry)
    }

    suspend fun getPasswordById(id: String): PasswordEntry? {
        return passwordDao.getPasswordById(id)
    }

    suspend fun deleteAllPasswords() {
        passwordDao.deleteAllPasswords()
    }

    fun getDecryptedPassword(encryptedPassword: String): String {
        return EncryptionUtil.decrypt(encryptedPassword)
    }
}
