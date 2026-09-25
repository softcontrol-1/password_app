package com.sifre.yoneticisi.ui

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.chip.Chip
import com.sifre.yoneticisi.R
import com.sifre.yoneticisi.SifreApp
import com.sifre.yoneticisi.data.model.PasswordEntry
import com.sifre.yoneticisi.databinding.ActivityMainBinding
import com.sifre.yoneticisi.ui.adapter.PasswordAdapter
import com.sifre.yoneticisi.ui.viewmodel.MainViewModel
import com.sifre.yoneticisi.ui.viewmodel.MainViewModelFactory
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val viewModel: MainViewModel by viewModels {
        MainViewModelFactory((application as SifreApp).repository)
    }
    private lateinit var passwordAdapter: PasswordAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupUI()
        observeUI()
    }

    private fun setupUI() {
        // Password list
        passwordAdapter = PasswordAdapter(
            context = this,
            onItemClick = { password -> 
                val intent = Intent(this, PasswordDetailActivity::class.java).apply {
                    putExtra("PASSWORD_ID", password.id)
                }
                startActivity(intent)
            },
            onDeleteClick = { password -> showDeleteConfirmation(password) }
        )
        binding.passwordList.apply {
            layoutManager = LinearLayoutManager(this@MainActivity)
            adapter = passwordAdapter
        }

        // FAB
        binding.addPasswordButton.setOnClickListener {
            startActivity(Intent(this, AddPasswordActivity::class.java))
        }

        // Search
        binding.searchInput.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                viewModel.setSearchQuery(s?.toString() ?: "")
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        // Initial setup for filter chips listener
        binding.filterChipGroup.setOnCheckedStateChangeListener { group, checkedIds ->
            if (checkedIds.isNotEmpty()) {
                val chip = findViewById<Chip>(checkedIds.first())
                viewModel.setCategory(chip?.text?.toString() ?: "Tümü")
            } else {
                // If nothing is checked, fallback to Tümü (or prevent unchecking the last chip)
                binding.chipAll.isChecked = true
            }
        }
    }

    private fun buildDynamicChips(categories: List<String>) {
        val currentSelectedId = binding.filterChipGroup.checkedChipId
        var currentSelectedText = "Tümü"
        if (currentSelectedId != View.NO_ID) {
            currentSelectedText = findViewById<Chip>(currentSelectedId)?.text?.toString() ?: "Tümü"
        }

        binding.filterChipGroup.removeAllViews()

        // Always add "Tümü"
        val chipAll = layoutInflater.inflate(R.layout.item_chip, binding.filterChipGroup, false) as Chip
        chipAll.id = View.generateViewId()
        chipAll.text = "Tümü"
        binding.filterChipGroup.addView(chipAll)
        if (currentSelectedText == "Tümü") {
            chipAll.isChecked = true
        }

        // Add dynamically
        categories.filter { it != "Tümü" && it.isNotBlank() }.forEach { category ->
            val chip = layoutInflater.inflate(R.layout.item_chip, binding.filterChipGroup, false) as Chip
            chip.id = View.generateViewId()
            chip.text = category
            binding.filterChipGroup.addView(chip)
            if (currentSelectedText == category) {
                chip.isChecked = true
            }
        }
    }

    private fun showDeleteConfirmation(password: PasswordEntry) {
        AlertDialog.Builder(this)
            .setTitle(R.string.delete_title)
            .setMessage(getString(R.string.delete_message, password.title))
            .setPositiveButton(R.string.delete) { _, _ ->
                viewModel.deletePassword(password)
            }
            .setNegativeButton(R.string.cancel, null)
            .show()
    }

    private fun observeUI() {
        lifecycleScope.launch {
            viewModel.passwords.collect { passwords ->
                passwordAdapter.submitList(passwords)
                binding.emptyState.visibility =
                    if (passwords.isEmpty()) View.VISIBLE else View.GONE
                binding.passwordList.visibility =
                    if (passwords.isEmpty()) View.GONE else View.VISIBLE
            }
        }

        lifecycleScope.launch {
            viewModel.uniqueCategories.collect { categories ->
                buildDynamicChips(categories)
            }
        }
    }
}
