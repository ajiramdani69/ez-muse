package id.ajiramdani.musemultiweb

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.graphics.Typeface
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private lateinit var urlInput: EditText
    private val prefs by lazy {
        getSharedPreferences("settings", MODE_PRIVATE)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val pad = (18 * resources.displayMetrics.density).toInt()

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(pad, pad, pad, pad)
            gravity = Gravity.TOP
        }

        val title = TextView(this).apply {
            text = "EZ Muse"
            textSize = 25f
            setTypeface(null, Typeface.BOLD)
        }

        val desc = TextView(this).apply {
            text = "Aplikasi multi-akun Muse berbasis WebView. Masukkan alamat website Muse."
            textSize = 14f
            setPadding(0, pad / 2, 0, pad)
        }

        urlInput = EditText(this).apply {
            hint = "https://alamat-website-muse"
            setSingleLine(true)
            setText(prefs.getString("url", ""))
            inputType = android.text.InputType.TYPE_CLASS_TEXT or
                android.text.InputType.TYPE_TEXT_VARIATION_URI
        }

        val save = Button(this).apply {
            text = "Simpan alamat website"
            setOnClickListener {
                val normalized = normalize(urlInput.text.toString())
                if (normalized == null) {
                    Toast.makeText(
                        this@MainActivity,
                        "Masukkan alamat HTTPS yang valid.",
                        Toast.LENGTH_LONG
                    ).show()
                } else {
                    prefs.edit().putString("url", normalized).apply()
                    urlInput.setText(normalized)
                    Toast.makeText(
                        this@MainActivity,
                        "Alamat tersimpan.",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }

        layout.addView(title)
        layout.addView(desc)
        layout.addView(
            urlInput,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        )
        layout.addView(save)

        val note = TextView(this).apply {
            text = "\nPilih akun untuk membuka ruang WebView terpisah."
            textSize = 13f
        }
        layout.addView(note)

        for (i in 1..5) {
            val button = Button(this).apply {
                text = "Buka Akun $i"
                setOnClickListener { openProfile(i) }
            }
            layout.addView(
                button,
                LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
                )
            )
        }

        val warning = TextView(this).apply {
            text = "\nCatatan: Login Google mungkin tidak didukung oleh WebView. Gunakan metode login resmi yang disediakan Muse."
            textSize = 12f
        }
        layout.addView(warning)

        setContentView(layout)
    }

    private fun normalize(raw: String): String? {
        var value = raw.trim()
        if (value.isEmpty()) return null

        if (!value.startsWith("https://", true)) {
            value = "https://$value"
        }

        val uri = runCatching {
            android.net.Uri.parse(value)
        }.getOrNull() ?: return null

        return if (
            uri.scheme == "https" &&
            !uri.host.isNullOrBlank()
        ) value else null
    }

    private fun openProfile(index: Int) {
        val url = normalize(urlInput.text.toString())
            ?: prefs.getString("url", null)
            ?: run {
                Toast.makeText(
                    this,
                    "Isi dan simpan alamat website Muse dulu.",
                    Toast.LENGTH_LONG
                ).show()
                return
            }

        val cls = when (index) {
            1 -> Profile1Activity::class.java
            2 -> Profile2Activity::class.java
            3 -> Profile3Activity::class.java
            4 -> Profile4Activity::class.java
            else -> Profile5Activity::class.java
        }

        startActivity(
            Intent(this, cls).putExtra("url", url)
        )
    }
}
