package com.example.aivideomaker

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.net.Uri
import android.widget.*
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {
    private val PICK_IMAGE = 101
    private var selectedImage: Uri? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(28, 32, 28, 24)
            setBackgroundColor(0xFF101318.toInt())
        }
        fun text(s: String, size: Float, color: Int = 0xFFFFFFFF.toInt()) =
            TextView(this).apply { text = s; textSize = size; setTextColor(color); setPadding(0, 12, 0, 12) }
        fun button(s: String, action: () -> Unit) = Button(this).apply {
            text = s; setOnClickListener { action() }
        }

        root.addView(text("✨ Hindi AI Video Maker", 26f))
        root.addView(text("Photo se video • Hindi voice • Reels/Shorts", 15f, 0xFFB8C2CC.toInt()))
        root.addView(button("📷 Photo chune", ::choosePhoto))
        root.addView(text("Abhi photo select nahi hui.", 16f).also { it.tag = "photoStatus" })
        root.addView(button("🎬 10 second video banaye", {
            Toast.makeText(this, "Starter version: agle step mein video export feature jodenge.", Toast.LENGTH_LONG).show()
        }))
        root.addView(button("🎥 30 second video banaye", {
            Toast.makeText(this, "AI motion generation ke liye API/service connect karni hogi.", Toast.LENGTH_LONG).show()
        }))
        root.addView(button("🎙 Hindi voice / script", {
            Toast.makeText(this, "Agla version Hindi voice aur script feature add karega.", Toast.LENGTH_LONG).show()
        }))
        root.addView(button("📁 Mere videos", {
            Toast.makeText(this, "Export feature add hone par videos yahan khulenge.", Toast.LENGTH_LONG).show()
        }))
        root.addView(text("Note: Yeh starter app hai. Real AI photo-to-video aur MP4 export ke liye agla development/API integration zaroori hai.", 13f, 0xFFFFD180.toInt()))
        setContentView(root)
    }

    private fun choosePhoto() {
        val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
            type = "image/*"
            addCategory(Intent.CATEGORY_OPENABLE)
        }
        startActivityForResult(intent, PICK_IMAGE)
    }

    @Deprecated("Deprecated Android callback kept for simple starter compatibility")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == PICK_IMAGE && resultCode == Activity.RESULT_OK) {
            selectedImage = data?.data
            Toast.makeText(this, "Photo select ho gayi!", Toast.LENGTH_SHORT).show()
        }
    }
}
