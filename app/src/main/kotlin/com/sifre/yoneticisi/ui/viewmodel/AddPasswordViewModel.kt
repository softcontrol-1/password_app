package com.sifre.yoneticisi.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.sifre.yoneticisi.data.repository.PasswordRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class AddPasswordViewModel(
    private val repository: PasswordRepository
) : ViewModel() {

    sealed class UIState {
        object Idle : UIState()
        object Success : UIState()
        data class Error(val message: String) : UIState()
    }

    private val _uiState = MutableStateFlow<UIState>(UIState.Idle)
    val uiState: StateFlow<UIState> = _uiState.asStateFlow()

    private var emoji1: String = ""
    private var emoji2: String = ""

    fun setEmoji1(emoji: String) {
        emoji1 = emoji
    }

    fun setEmoji2(emoji: String) {
        emoji2 = emoji
    }

    fun getEmoji1(): String = emoji1
    fun getEmoji2(): String = emoji2

    fun addPassword(
        title: String,
        username: String,
        password: String,
        website: String = "",
        category: String = "Tümü"
    ) {
        viewModelScope.launch {
            try {
                if (emoji1.isEmpty() || emoji2.isEmpty()) {
                    _uiState.value = UIState.Error("Lütfen 2 emoji seçin!")
                    return@launch
                }

                repository.addPassword(
                    title = title,
                    username = username,
                    password = password,
                    emoji1 = emoji1,
                    emoji2 = emoji2,
                    website = website,
                    category = category
                )
                _uiState.value = UIState.Success
            } catch (e: Exception) {
                _uiState.value = UIState.Error("Hata: ${e.message}")
            }
        }
    }
}

@Suppress("UNCHECKED_CAST")
class AddPasswordViewModelFactory(
    private val repository: PasswordRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return AddPasswordViewModel(repository) as T
    }
}
