package com.sifre.yoneticisi.ui.adapter

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.sifre.yoneticisi.R
import com.sifre.yoneticisi.data.model.PasswordEntry
import com.sifre.yoneticisi.databinding.ItemPasswordBinding
import com.sifre.yoneticisi.util.EncryptionUtil

class PasswordAdapter(
    private val context: Context,
    private val onItemClick: (PasswordEntry) -> Unit,
    private val onDeleteClick: (PasswordEntry) -> Unit
) : ListAdapter<PasswordEntry, PasswordAdapter.PasswordViewHolder>(PasswordDiffCallback()) {

    inner class PasswordViewHolder(private val binding: ItemPasswordBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(password: PasswordEntry) {
            binding.emoji1.text = password.emoji1
            binding.emoji2.text = password.emoji2
            binding.title.text = password.title
            binding.username.text = password.username

            binding.copyButton.setOnClickListener {
                try {
                    val decryptedPassword = EncryptionUtil.decrypt(password.encryptedPassword)
                    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                    val clip = ClipData.newPlainText("password", decryptedPassword)
                    clipboard.setPrimaryClip(clip)
                    Toast.makeText(context, R.string.password_copied, Toast.LENGTH_SHORT).show()
                } catch (e: Exception) {
                    Toast.makeText(context, "Hata: ${e.message}", Toast.LENGTH_SHORT).show()
                }
            }

            binding.cardView.setOnClickListener {
                onItemClick(password)
            }

            binding.cardView.setOnLongClickListener {
                onDeleteClick(password)
                true
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PasswordViewHolder {
        val binding = ItemPasswordBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return PasswordViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PasswordViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
}

class PasswordDiffCallback : DiffUtil.ItemCallback<PasswordEntry>() {
    override fun areItemsTheSame(oldItem: PasswordEntry, newItem: PasswordEntry): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(oldItem: PasswordEntry, newItem: PasswordEntry): Boolean {
        return oldItem == newItem
    }
}
