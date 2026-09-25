package com.sifre.yoneticisi.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.GridLayout
import android.widget.TextView
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.sifre.yoneticisi.R
import com.sifre.yoneticisi.databinding.BottomSheetEmojiBinding

class EmojiBottomSheetFragment : BottomSheetDialogFragment() {

    private var _binding: BottomSheetEmojiBinding? = null
    private val binding get() = _binding!!

    private var onEmojiSelected: ((String) -> Unit)? = null

    companion object {
        fun newInstance(onSelected: (String) -> Unit): EmojiBottomSheetFragment {
            return EmojiBottomSheetFragment().apply {
                onEmojiSelected = onSelected
            }
        }
    }

    data class EmojiCategory(val title: String, val emojis: List<String>)

    private val categories = listOf(
        EmojiCategory(
            "Güvenlik & Erişim",
            listOf("🔒", "🔓", "🔑", "🗝️", "🛡️", "🔐", "🔏", "🚪", "📛", "🛂", "🛑", "🚧")
        ),
        EmojiCategory(
            "Finans & İş",
            listOf("💳", "💰", "💵", "🏦", "💼", "📊", "📈", "🧾", "🪙", "💶", "💷", "🧾")
        ),
        EmojiCategory(
            "Teknoloji & Sosyal",
            listOf("💻", "📱", "✉️", "🌐", "🛒", "🎮", "🏠", "🏢", "🎧", "📸", "📺", "🕹️")
        ),
        EmojiCategory(
            "Eğlence & Hobi",
            listOf("🎨", "🎬", "🎤", "🎵", "🎸", "📚", "⚽", "🏀", "🎲", "🧩", "✈️", "🚀")
        ),
        EmojiCategory(
            "Doğa & Yiyecek",
            listOf("🌍", "🌙", "⭐", "🔥", "💧", "🍕", "🍔", "🍎", "☕", "🍺", "🌸", "🍀")
        )
    )

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = BottomSheetEmojiBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.closeButton.setOnClickListener { dismiss() }
        binding.cancelButton.setOnClickListener { dismiss() }

        buildEmojiGrid()
    }

    private fun buildEmojiGrid() {
        val container = binding.emojiCategoriesContainer
        val context = requireContext()

        categories.forEach { category ->
            // Category title
            val titleView = TextView(context).apply {
                text = category.title
                textSize = 12f
                setTextColor(resources.getColor(R.color.md_theme_onSurfaceVariant, null))
                typeface = android.graphics.Typeface.create("monospace", android.graphics.Typeface.NORMAL)
                letterSpacing = 0.05f
                setPadding(8, 24, 8, 12)
            }
            container.addView(titleView)

            // Emoji grid
            val gridLayout = GridLayout(context).apply {
                columnCount = 4
                layoutParams = ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
                )
            }

            category.emojis.forEach { emoji ->
                val emojiView = TextView(context).apply {
                    text = emoji
                    textSize = 24f
                    gravity = android.view.Gravity.CENTER
                    val size = (64 * resources.displayMetrics.density).toInt()
                    val margin = (6 * resources.displayMetrics.density).toInt()
                    layoutParams = GridLayout.LayoutParams().apply {
                        width = 0
                        height = size
                        columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f)
                        setMargins(margin, margin, margin, margin)
                    }
                    setBackgroundColor(resources.getColor(R.color.md_theme_surfaceContainerLow, null))
                    isClickable = true
                    isFocusable = true
                    foreground = resources.getDrawable(
                        android.R.drawable.list_selector_background, null
                    )

                    setOnClickListener {
                        onEmojiSelected?.invoke(emoji)
                        dismiss()
                    }
                }
                gridLayout.addView(emojiView)
            }

            container.addView(gridLayout)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
