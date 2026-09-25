package com.sifre.yoneticisi.ui

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.os.Bundle
import android.text.InputType
import android.text.method.PasswordTransformationMethod
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.sifre.yoneticisi.R
import com.sifre.yoneticisi.SifreApp
import com.sifre.yoneticisi.databinding.ActivityPasswordDetailBinding
import com.sifre.yoneticisi.ui.viewmodel.PasswordDetailViewModel
import com.sifre.yoneticisi.ui.viewmodel.PasswordDetailViewModelFactory
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class PasswordDetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityPasswordDetailBinding
    private val viewModel: PasswordDetailViewModel by viewModels {
        PasswordDetailViewModelFactory((application as SifreApp).repository)
    }

    private var isPasswordVisible = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPasswordDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val passwordId = intent.getStringExtra("PASSWORD_ID")
        if (passwordId == null) {
            finish()
            return
        }

        viewModel.loadPassword(passwordId)
        setupUI()
        observeUI()
    }

    private fun setupUI() {
        binding.backButton.setOnClickListener { finish() }

        binding.detailPassword.transformationMethod = PasswordTransformationMethod.getInstance()

        binding.togglePasswordButton.setOnClickListener {
            isPasswordVisible = !isPasswordVisible
            if (isPasswordVisible) {
                binding.detailPassword.transformationMethod = null
                binding.togglePasswordButton.setImageResource(R.drawable.ic_visibility_off)
            } else {
                binding.detailPassword.transformationMethod = PasswordTransformationMethod.getInstance()
                binding.togglePasswordButton.setImageResource(R.drawable.ic_visibility)
            }
        }

        binding.copyPasswordButton.setOnClickListener {
            val decryptedPassword = viewModel.decryptedPassword.value
            if (decryptedPassword.isNotBlank() && !decryptedPassword.startsWith("Hata")) {
                val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                val clip = ClipData.newPlainText("password", decryptedPassword)
                clipboard.setPrimaryClip(clip)
                Toast.makeText(this, R.string.password_copied, Toast.LENGTH_SHORT).show()
            }
        }

        binding.deleteButton.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle(R.string.delete_title)
                .setMessage(getString(R.string.delete_message, viewModel.passwordEntry.value?.title ?: ""))
                .setPositiveButton(R.string.delete) { _, _ ->
                    viewModel.deletePassword()
                    finish()
                }
                .setNegativeButton(R.string.cancel, null)
                .show()
        }
    }

    private fun observeUI() {
        lifecycleScope.launch {
            viewModel.passwordEntry.collect { entry ->
                entry?.let {
                    binding.detailTitle.text = it.title
                    binding.detailAppName.text = it.title
                    binding.detailUsername.text = it.username.ifBlank { "Yok" }
                    binding.detailEmoji1.text = it.emoji1
                    binding.detailEmoji2.text = it.emoji2
                    binding.detailCategory.text = it.category

                    if (it.website.isNotBlank()) {
                        binding.websiteSection.visibility = View.VISIBLE
                        binding.detailWebsite.text = it.website
                    } else {
                        binding.websiteSection.visibility = View.GONE
                    }

                    val sdf = SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.getDefault())
                    binding.detailDate.text = sdf.format(Date(it.createdAt))
                }
            }
        }

        lifecycleScope.launch {
            viewModel.decryptedPassword.collect { password ->
                binding.detailPassword.text = password
            }
        }
    }
}
