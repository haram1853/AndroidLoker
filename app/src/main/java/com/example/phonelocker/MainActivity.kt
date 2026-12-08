package com.example.phonelocker

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.WindowManager
import android.text.InputType
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

/**
 * Safe visual demo only.
 * It does not lock the Android device or block system navigation/recovery.
 */
class MainActivity : Activity() {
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
        showPasswordScreen()
    }

    private fun showPasswordScreen(showSovietImages: Boolean = false) {
        enableImmersiveAppearance()

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(24, 28, 24, 24)
            setBackgroundColor(0xFF050505.toInt())
        }

        layout.addView(TextView(this).apply {
            text = "ТЕЛЕФОН ЗАБЛОКИРОВАН"
            textSize = 21f
            gravity = Gravity.CENTER
            setTextColor(0xFFFFFFFF.toInt())
        }, LinearLayout.LayoutParams(-1, -2))

        if (showSovietImages) {
            layout.addView(TextView(this).apply {
                text = "НЕВЕРНЫЙ ПАРОЛЬ"
                textSize = 17f
                gravity = Gravity.CENTER
                setTextColor(0xFFFF5252.toInt())
            }, LinearLayout.LayoutParams(-1, -2).apply {
                topMargin = 14
            })

            val gallery = WebView(this).apply {
                settings.javaScriptEnabled = false
                settings.loadsImagesAutomatically = true
                webViewClient = WebViewClient()
                setBackgroundColor(0xFF050505.toInt())
                loadDataWithBaseURL(
                    "https://commons.wikimedia.org/",
                    """
                    <!doctype html>
                    <html><head><meta name="viewport" content="width=device-width, initial-scale=1">
                    <style>
                      body { margin:0; padding:8px; background:#050505; color:#eee;
                             font-family:sans-serif; text-align:center; }
                      .row { display:flex; gap:8px; justify-content:center; }
                      figure { margin:0; width:48%; }
                      img { width:100%; height:170px; object-fit:cover; border-radius:8px;
                            background:#222; }
                      figcaption { font-size:13px; padding:5px 0 10px; }
                      .flag { width:100%; height:105px; object-fit:contain; }
                      small { color:#aaa; font-size:10px; }
                    </style></head><body>
                    <div class="row">
                      <figure>
                        <img src="https://commons.wikimedia.org/wiki/Special:FilePath/Lenin_in_1920.jpg">
                        <figcaption>Владимир Ленин</figcaption>
                      </figure>
                      <figure>
                        <img src="https://commons.wikimedia.org/wiki/Special:FilePath/State_portrait_of_Stalin.jpg">
                        <figcaption>Иосиф Сталин</figcaption>
                      </figure>
                    </div>
                    <img class="flag" src="https://commons.wikimedia.org/wiki/Special:FilePath/Flag_of_the_Soviet_Union.svg">
                    <div>Флаг СССР</div>
                    <small>Исторические изображения: Wikimedia Commons</small>
                    </body></html>
                    """.trimIndent(),
                    "text/html",
                    "UTF-8",
                    null
                )
            }
            layout.addView(gallery, LinearLayout.LayoutParams(-1, 300).apply {
                topMargin = 8
                bottomMargin = 8
            })
        }

        passwordField = EditText(this).apply {
            hint = "Введите пароль"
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
                topMargin = 24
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
            showPasswordScreen(showSovietImages = true)
        }
    }

    override fun onResume() {
        super.onResume()
        enableImmersiveAppearance()
    }
}
