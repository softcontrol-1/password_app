package com.sifre.yoneticisi.ui

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.sifre.yoneticisi.SifreApp
import com.sifre.yoneticisi.databinding.ActivityAddPasswordBinding
import com.sifre.yoneticisi.ui.viewmodel.AddPasswordViewModel
import com.sifre.yoneticisi.ui.viewmodel.AddPasswordViewModelFactory
import com.sifre.yoneticisi.ui.viewmodel.MainViewModel
import com.sifre.yoneticisi.ui.viewmodel.MainViewModelFactory
import kotlinx.coroutines.launch

class AddPasswordActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddPasswordBinding
    private val viewModel: AddPasswordViewModel by viewModels {
        AddPasswordViewModelFactory((application as SifreApp).repository)
    }
    
    // We use MainViewModel just to quickly get the categories
    private val mainViewModel: MainViewModel by viewModels {
        MainViewModelFactory((application as SifreApp).repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddPasswordBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupUI()
        observeUI()
    }

    private fun setupUI() {
        // Back button
        binding.backButton.setOnClickListener { finish() }

        // Emoji slot 1
        binding.emoji1Slot.setOnClickListener {
            showEmojiPicker { emoji ->
                viewModel.setEmoji1(emoji)
                binding.emoji1Display.text = emoji
            }
        }

        // Emoji slot 2
        binding.emoji2Slot.setOnClickListener {
            showEmojiPicker { emoji ->
                viewModel.setEmoji2(emoji)
                binding.emoji2Display.text = emoji
            }
        }

        // Save button
        binding.saveButton.setOnClickListener {
            val title = binding.titleInput.text.toString().trim()
            val username = binding.usernameInput.text.toString().trim()
            val password = binding.passwordInput.text.toString()
            val website = binding.websiteInput.text.toString().trim()
            val category = binding.categoryInput.text.toString().trim().ifEmpty { "Tümü" }

            if (title.isBlank() || password.isBlank()) {
                binding.errorText.text = getString(com.sifre.yoneticisi.R.string.error_title_required)
                binding.errorText.visibility = View.VISIBLE
                return@setOnClickListener
            }

            binding.errorText.visibility = View.GONE
            viewModel.addPassword(
                title = title,
                username = username,
                password = password,
                website = website,
                category = category
            )
        }
    }

    private fun showEmojiPicker(onSelected: (String) -> Unit) {
        val bottomSheet = EmojiBottomSheetFragment.newInstance(onSelected)
        bottomSheet.show(supportFragmentManager, "emoji_picker")
    }

    private fun observeUI() {
        lifecycleScope.launch {
            viewModel.uiState.collect { state ->
                when (state) {
                    is AddPasswordViewModel.UIState.Success -> {
                        finish()
                    }
                    is AddPasswordViewModel.UIState.Error -> {
                        binding.errorText.text = state.message
                        binding.errorText.visibility = View.VISIBLE
                    }
                    else -> {}
                }
            }
        }

        lifecycleScope.launch {
            mainViewModel.uniqueCategories.collect { categories ->
                val adapter = ArrayAdapter(
                    this@AddPasswordActivity,
                    android.R.layout.simple_dropdown_item_1line,
                    categories.filter { it != "Tümü" }
                )
                binding.categoryInput.setAdapter(adapter)
            }
        }
    }
}
