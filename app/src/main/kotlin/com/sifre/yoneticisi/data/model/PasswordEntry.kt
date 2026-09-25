package com.sifre.yoneticisi.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(tableName = "passwords")
data class PasswordEntry(
    @PrimaryKey
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val username: String,
    val encryptedPassword: String,
    val emoji1: String,
    val emoji2: String,
    val website: String = "",
    val category: String = "Tümü",
    val notes: String = "",
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)
