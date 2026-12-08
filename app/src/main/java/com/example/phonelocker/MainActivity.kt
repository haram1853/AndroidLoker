package com.example.phonelocker

import android.app.Activity
import android.os.Bundle
import android.os.Handler
import android.os.Looper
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
    private val handler = Handler(Looper.getMainLooper())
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

    private fun showPasswordScreen() {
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

    private fun showWrongPasswordOverlay() {
        enableImmersiveAppearance()

        val overlay = WebView(this).apply {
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
                  * { box-sizing:border-box; }
                  html,body { margin:0; width:100%; height:100%; overflow:hidden;
                    background:#050505; color:#fff; font-family:sans-serif; }
                  body { display:flex; flex-direction:column; justify-content:center;
                    align-items:center; padding:14px; }
                  h2 { color:#ff5252; font-size:22px; margin:0 0 18px; text-align:center; }
                  .portraits { display:flex; width:100%; gap:10px; justify-content:center; }
                  figure { width:50%; margin:0; text-align:center; }
                  .portrait { width:100%; height:42vh; object-fit:cover;
                    border-radius:10px; background:#222; }
                  figcaption { font-size:15px; padding:8px 0; }
                  .flag { width:88%; height:22vh; object-fit:contain; margin-top:10px; }
                  .caption { font-size:17px; margin-top:4px; }
                </style></head><body>
                  <h2>НЕВЕРНЫЙ ПАРОЛЬ</h2>
                  <div class="portraits">
                    <figure>
                      <img class="portrait" src="https://commons.wikimedia.org/wiki/Special:FilePath/Lenin_in_1920.jpg">
                      <figcaption>Владимир Ленин</figcaption>
                    </figure>
                    <figure>
                      <img class="portrait" src="https://commons.wikimedia.org/wiki/Special:FilePath/State_portrait_of_Stalin.jpg">
                      <figcaption>Иосиф Сталин</figcaption>
                    </figure>
                  </div>
                  <img class="flag" src="https://commons.wikimedia.org/wiki/Special:FilePath/Flag_of_the_Soviet_Union.svg">
                  <div class="caption">Флаг СССР</div>
                </body></html>
                """.trimIndent(),
                "text/html",
                "UTF-8",
                null
            )
        }

        setContentView(overlay, WindowManager.LayoutParams(
            WindowManager.LayoutParams.MATCH_PARENT,
            WindowManager.LayoutParams.MATCH_PARENT
        ))

        handler.removeCallbacksAndMessages(null)
        handler.postDelayed({
            if (!isFinishing && !isDestroyed) showPasswordScreen()
        }, 4000L)
    }

    private fun checkPassword() {
        if (passwordField.text.toString() == demoPassword) {
            handler.removeCallbacksAndMessages(null)
            Toast.makeText(this, "Демо разблокировано", Toast.LENGTH_SHORT).show()
            finish()
        } else {
            showWrongPasswordOverlay()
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
