package com.sifre.yoneticisi

import android.app.Application
import com.sifre.yoneticisi.data.db.SifreDatabase
import com.sifre.yoneticisi.data.repository.PasswordRepository

class SifreApp : Application() {
    lateinit var database: SifreDatabase
    lateinit var repository: PasswordRepository

    override fun onCreate() {
        super.onCreate()
        database = SifreDatabase.getDatabase(this)
        repository = PasswordRepository(database.passwordDao())
    }
}
