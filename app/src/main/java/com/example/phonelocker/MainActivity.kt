package com.example.phonelocker

import android.app.Activity
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.Gravity
import android.view.View
import android.view.WindowManager
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import android.text.InputType

/**
 * Safe visual demo only.
 * It does not lock the Android device or block system navigation/recovery.
 */
class MainActivity : Activity() {
    private val handler = Handler(Looper.getMainLooper())
    private val demoPassword = "247096"
    private lateinit var passwordField: EditText

    @Suppress("DEPRECATION")
    private fun enableImmersiveAppearance() {
        window.decorView.systemUiVisibility =
            View.SYSTEM_UI_FLAG_FULLSCREEN or
            View.SYSTEM_UI_FLAG_HIDE_NAVIGATION or
            View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY or
            View.SYSTEM_UI_FLAG_LAYOUT_STABLE
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        showIntroFlicker()
    }

    private fun showIntroFlicker() {
        enableImmersiveAppearance()
        val flash = View(this).apply {
            setBackgroundColor(0xFF000000.toInt())
        }
        setContentView(flash)

        // Brief, low-intensity grey flicker; avoids bright strobe flashes.
        val frames = intArrayOf(
            0xFF000000.toInt(),
            0xFF202020.toInt(),
            0xFF000000.toInt(),
            0xFF292929.toInt(),
            0xFF000000.toInt()
        )
        frames.forEachIndexed { index, color ->
            handler.postDelayed({ flash.setBackgroundColor(color) }, index * 150L)
        }
        handler.postDelayed({ showPasswordScreen() }, 1000L)
    }

    private fun showPasswordScreen() {
        enableImmersiveAppearance()
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
            setBackgroundColor(0xFF050505.toInt())
        }

        layout.addView(TextView(this).apply {
            text = "ТЕЛЕФОН ЗАБЛОКИРОВАН"
            textSize = 21f
            gravity = Gravity.CENTER
            setTextColor(0xFFFFFFFF.toInt())
        }, LinearLayout.LayoutParams(-1, -2))

        passwordField = EditText(this).apply {
            hint = "Специальный пароль"
            gravity = Gravity.CENTER
            setHintTextColor(0xFF888888.toInt())
            setTextColor(0xFFFFFFFF.toInt())
            inputType = InputType.TYPE_CLASS_NUMBER or
                InputType.TYPE_NUMBER_VARIATION_PASSWORD
            setSingleLine(true)
        }
        layout.addView(
            passwordField,
            LinearLayout.LayoutParams(-1, -2).apply {
                topMargin = 32
                bottomMargin = 16
            }
        )

        layout.addView(Button(this).apply {
            text = "РАЗБЛОКИРОВАТЬ"
            setOnClickListener { checkPassword() }
        }, LinearLayout.LayoutParams(-1, 54))

        setContentView(layout)
    }

    private fun checkPassword() {
        if (passwordField.text.toString() == demoPassword) {
            Toast.makeText(this, "Демо разблокировано", Toast.LENGTH_SHORT).show()
            finish()
        } else {
            passwordField.text.clear()
            Toast.makeText(this, "Неверный пароль", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onResume() {
        super.onResume()
        enableImmersiveAppearance()
    }

    override fun onDestroy() {
        handler.removeCallbacksAndMessages(null)
        super.onDestroy()
    }
}
