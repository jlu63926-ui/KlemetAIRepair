package com.klemet.airepair

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.net.Uri
import android.graphics.Color
import android.view.Gravity
import android.widget.*
import android.graphics.Typeface

class MainActivity : Activity() {

    private var selectedVideo: Uri? = null
    private lateinit var status: TextView
    private lateinit var repairButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = Color.rgb(10, 15, 30)
        window.navigationBarColor = Color.rgb(10, 15, 30)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 30, 28, 30)
            setBackgroundColor(Color.rgb(10, 15, 30))
        }

        val title = TextView(this).apply {
            text = "KLEMET AI"
            textSize = 32f
            setTextColor(Color.WHITE)
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "VIDEO REPAIR"
            textSize = 17f
            setTextColor(Color.rgb(60, 170, 255))
            gravity = Gravity.CENTER
        }

        val chooseButton = Button(this).apply {
            text = "PILIH VIDEO"
            setOnClickListener {
                val intent = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
                    addCategory(Intent.CATEGORY_OPENABLE)
                    type = "video/*"
                }
                startActivityForResult(intent, 100)
            }
        }

        repairButton = Button(this).apply {
            text = "PERBAIKI DENGAN AI"
            isEnabled = false
            setOnClickListener {
                status.text =
                    "Server AI belum terhubung."
            }
        }

        status = TextView(this).apply {
            text = "Pilih video untuk memulai"
            textSize = 14f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(Space(this),
            LinearLayout.LayoutParams(1, 35))
        layout.addView(chooseButton)
        layout.addView(repairButton)
        layout.addView(status)

        setContentView(layout)
    }

    @Deprecated("Legacy Android picker callback")
    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == 100 && resultCode == RESULT_OK) {
            selectedVideo = data?.data
            if (selectedVideo != null) {
                status.text = "Video berhasil dipilih"
                repairButton.isEnabled = true
            }
        }
    }
}
