package com.langclient.app

import android.app.Activity
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {

    private val bg = Color.rgb(16, 23, 34)
    private val panel = Color.rgb(25, 35, 49)
    private val accent = Color.rgb(125, 160, 205)
    private val muted = Color.rgb(145, 158, 178)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.decorView.systemUiVisibility =
            View.SYSTEM_UI_FLAG_FULLSCREEN or
            View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY

        showLoading()
    }

    private fun text(value: String, size: Float, color: Int): TextView {
        return TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            typeface = Typeface.create("sans-serif", Typeface.NORMAL)
        }
    }

    private fun background(color: Int, radius: Float): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = radius
        }
    }

    private fun showLoading() {
        val root = FrameLayout(this).apply {
            setBackgroundColor(bg)
        }

        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
        }

        content.addView(text("LANG", 42f, Color.WHITE).apply {
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
        })

        content.addView(text("CLIENT", 17f, accent).apply {
            gravity = Gravity.CENTER
            letterSpacing = 0.35f
        })

        val progress = ProgressBar(this).apply {
            indeterminateTintList =
                android.content.res.ColorStateList.valueOf(accent)
        }

        content.addView(progress, LinearLayout.LayoutParams(42, 42).apply {
            topMargin = 28
        })

        content.addView(text("INITIALIZING CLIENT", 10f, muted).apply {
            gravity = Gravity.CENTER
        }, LinearLayout.LayoutParams(-2, -2).apply {
            topMargin = 16
        })

        root.addView(content, FrameLayout.LayoutParams(-1, -1))
        setContentView(root)

        Handler(Looper.getMainLooper()).postDelayed({
            showMenu()
        }, 1800)
    }

    private fun showMenu() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 18, 24, 18)
            setBackgroundColor(bg)
        }

        val header = LinearLayout(this).apply {
            gravity = Gravity.CENTER_VERTICAL
            orientation = LinearLayout.HORIZONTAL
        }

        val brand = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        brand.addView(text("LANG CLIENT", 23f, Color.WHITE).apply {
            typeface = Typeface.DEFAULT_BOLD
        })

        brand.addView(text("BETA  •  ANDROID EDITION", 10f, accent))

        header.addView(brand, LinearLayout.LayoutParams(0, -2, 1f))
        header.addView(text("●  CLIENT READY", 10f, accent))

        root.addView(header)

        val divider = View(this).apply {
            setBackgroundColor(Color.rgb(48, 62, 80))
        }

        root.addView(divider, LinearLayout.LayoutParams(-1, 1).apply {
            topMargin = 14
            bottomMargin = 16
        })

        val body = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }

        val left = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        left.addView(text("WELCOME BACK", 11f, muted))

        left.addView(text("Your world. Your server.", 24f, Color.WHITE).apply {
            typeface = Typeface.DEFAULT_BOLD
            setPadding(0, 8, 0, 8)
        })

        left.addView(text(
            "Connect to your favorite multiplayer experience.",
            12f, muted
        ))

        val connect = Button(this).apply {
            text = "SERVER BROWSER"
            setTextColor(Color.WHITE)
            background = background(accent, 14f)
            setOnClickListener { showPage("SERVER BROWSER",
                "Server browser integration is coming soon.") }
        }

        left.addView(connect, LinearLayout.LayoutParams(-1, 52).apply {
            topMargin = 24
        })

        body.addView(left, LinearLayout.LayoutParams(0, -1, 1.7f).apply {
            rightMargin = 22
        })

        val right = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        addMenuButton(right, "PROFILE", "Player identity")
        addMenuButton(right, "SETTINGS", "Client preferences")
        addMenuButton(right, "ABOUT", "Version and information")

        body.addView(right, LinearLayout.LayoutParams(0, -1, 1f))

        root.addView(body, LinearLayout.LayoutParams(-1, 0, 1f))

        root.addView(text(
            "LANG CLIENT BETA  •  v0.1.0  •  BUILD PREVIEW",
            9f, muted
        ).apply {
            gravity = Gravity.CENTER
            setPadding(0, 10, 0, 0)
        })

        setContentView(root)
    }

    private fun addMenuButton(parent: LinearLayout, title: String, subtitle: String) {
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(16, 12, 12, 12)
            background = background(panel, 16f)
            isClickable = true
            isFocusable = true
            setOnClickListener {
                showPage(title, subtitle)
            }
        }

        card.addView(text(title, 13f, Color.WHITE).apply {
            typeface = Typeface.DEFAULT_BOLD
        })

        card.addView(text(subtitle, 10f, muted).apply {
            setPadding(0, 5, 0, 0)
        })

        parent.addView(card, LinearLayout.LayoutParams(-1, 0, 1f).apply {
            bottomMargin = 9
        })
    }

    private fun showPage(title: String, description: String) {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(30, 24, 30, 24)
            setBackgroundColor(bg)
        }

        root.addView(text(title, 25f, Color.WHITE).apply {
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
        })

        root.addView(text(description, 13f, muted).apply {
            gravity = Gravity.CENTER
            setPadding(0, 12, 0, 20)
        })

        val back = Button(this).apply {
            text = "BACK TO HOME"
            setOnClickListener { showMenu() }
        }

        root.addView(back)
        setContentView(root)
    }
}
