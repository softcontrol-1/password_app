package com.sifre.yoneticisi.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.sifre.yoneticisi.data.model.PasswordEntry
import com.sifre.yoneticisi.data.repository.PasswordRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PasswordDetailViewModel(
    private val repository: PasswordRepository
) : ViewModel() {

    private val _passwordEntry = MutableStateFlow<PasswordEntry?>(null)
    val passwordEntry: StateFlow<PasswordEntry?> = _passwordEntry.asStateFlow()

    private val _decryptedPassword = MutableStateFlow("")
    val decryptedPassword: StateFlow<String> = _decryptedPassword.asStateFlow()

    fun loadPassword(id: String) {
        viewModelScope.launch {
            val entry = repository.getPasswordById(id)
            if (entry != null) {
                _passwordEntry.value = entry
                try {
                    _decryptedPassword.value = repository.getDecryptedPassword(entry.encryptedPassword)
                } catch (e: Exception) {
                    _decryptedPassword.value = "Hata: Şifre çözülemedi"
                }
            }
        }
    }

    fun deletePassword() {
        viewModelScope.launch {
            _passwordEntry.value?.let {
                repository.deletePassword(it)
            }
        }
    }
}

@Suppress("UNCHECKED_CAST")
class PasswordDetailViewModelFactory(
    private val repository: PasswordRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return PasswordDetailViewModel(repository) as T
    }
}
