package pt.leonida.launcher

import android.app.Activity
import android.app.AlertDialog
import android.app.WallpaperManager
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.*

class MainActivity : Activity() {
    private val pink = Color.rgb(255, 65, 205)
    private val dark = Color.rgb(24, 8, 48)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(35, 10, 65)
        window.navigationBarColor = Color.rgb(20, 5, 35)
        val root = FrameLayout(this)
        root.background = resources.getDrawable(R.drawable.wallpaper_gta6, theme)
        val shade = View(this).apply {
            setBackgroundColor(0x55080020)
        }
        root.addView(shade, FrameLayout.LayoutParams(-1, -1))
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 38, 22, 18)
        }
        root.addView(content, FrameLayout.LayoutParams(-1, -1))

        val header = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL }
        val clock = TextView(this).apply {
            text = "20:47\nSeg, 22 Dez"
            textSize = 29f
            setTextColor(Color.WHITE)
            setShadowLayer(8f, 0f, 2f, Color.BLACK)
            typeface = android.graphics.Typeface.DEFAULT_BOLD
        }
        header.addView(clock, LinearLayout.LayoutParams(0, -2, 1f))
        val weather = TextView(this).apply {
            text = "☀ 24°C\nLimpo • Leonida"
            textSize = 16f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(14, 12, 14, 12)
            background = rounded(0xAA260A55.toInt(), pink, 24)
        }
        header.addView(weather)
        content.addView(header)

        val spacer = Space(this)
        content.addView(spacer, LinearLayout.LayoutParams(1, 0, 1f))

        val search = TextView(this).apply {
            text = "🔎   Pesquisar…       🎙"
            textSize = 18f
            setTextColor(Color.WHITE)
            setPadding(20, 15, 20, 15)
            background = rounded(0xDD160B32.toInt(), pink, 28)
        }
        content.addView(search)

        val apps = listOf(
            listOf("☎" to "Telefone", "●●●" to "Mensagens", "🌐" to "Chrome", "📷" to "Câmara", "▣" to "Galeria", "▶" to "Play Store"),
            listOf("▶" to "YouTube", "♫" to "Spotify", "⌖" to "Maps", "⚙" to "Definições", "◷" to "Relógio", "☀" to "Clima")
        )
        for (row in apps) {
            val line = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER
                setPadding(0, 18, 0, 0)
            }
            row.forEach { (symbol, label) ->
                val tile = LinearLayout(this).apply {
                    orientation = LinearLayout.VERTICAL
                    gravity = Gravity.CENTER
                    val icon = TextView(this@MainActivity).apply {
                        text = symbol
                        textSize = 27f
                        gravity = Gravity.CENTER
                        setTextColor(Color.WHITE)
                        background = rounded(0xDD35106A.toInt(), pink, 22)
                    }
                    addView(icon, LinearLayout.LayoutParams(58, 58))
                    val name = TextView(this@MainActivity).apply {
                        text = label
                        textSize = 10.5f
                        gravity = Gravity.CENTER
                        setTextColor(Color.WHITE)
                        setShadowLayer(4f, 0f, 1f, Color.BLACK)
                    }
                    addView(name)
                    setOnClickListener { launchApp(label) }
                }
                line.addView(tile, LinearLayout.LayoutParams(0, -2, 1f))
            }
            content.addView(line)
        }

        val dock = TextView(this).apply {
            text = "  Rockstar  │  • • •  │  GTA VI  │  🌴  "
            textSize = 19f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
            setPadding(8, 15, 8, 15)
            background = rounded(0xDD17072F.toInt(), pink, 30)
            setOnClickListener { showApps() }
        }
        content.addView(dock, LinearLayout.LayoutParams(-1, -2).apply { topMargin = 18 })
        setContentView(root)
    }

    private fun rounded(color: Int, stroke: Int, radius: Int): android.graphics.drawable.Drawable {
        val d = android.graphics.drawable.GradientDrawable()
        d.setColor(color)
        d.cornerRadius = radius.toFloat()
        d.setStroke(2, stroke)
        return d
    }

    private fun launchApp(label: String) {
        val intent = when (label) {
            "Telefone" -> Intent(Intent.ACTION_DIAL)
            "Mensagens" -> Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_APP_MESSAGING)
            "Chrome" -> Intent(Intent.ACTION_VIEW, android.net.Uri.parse("https://www.google.com"))
            "Câmara" -> Intent("android.media.action.IMAGE_CAPTURE")
            "Galeria" -> Intent(Intent.ACTION_VIEW).setType("image/*")
            "Play Store" -> Intent(Intent.ACTION_VIEW, android.net.Uri.parse("market://details?id=com.android.chrome"))
            "YouTube" -> Intent(Intent.ACTION_VIEW, android.net.Uri.parse("https://www.youtube.com"))
            "Spotify" -> Intent(Intent.ACTION_VIEW, android.net.Uri.parse("https://open.spotify.com"))
            "Maps" -> Intent(Intent.ACTION_VIEW, android.net.Uri.parse("geo:0,0?q=Leonida"))
            "Definições" -> Intent(android.provider.Settings.ACTION_SETTINGS)
            "Relógio" -> Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_APP_CLOCK)
            else -> Intent(Intent.ACTION_VIEW, android.net.Uri.parse("https://weather.com"))
        }
        try { startActivity(intent) } catch (_: Exception) {
            Toast.makeText(this, "Aplicação não disponível neste dispositivo", Toast.LENGTH_SHORT).show()
        }
    }

    private fun showApps() {
        val pm = packageManager
        val apps = pm.getInstalledApplications(0)
            .filter { pm.getLaunchIntentForPackage(it.packageName) != null }
            .sortedBy { pm.getApplicationLabel(it).toString().lowercase() }
        val names = apps.map { pm.getApplicationLabel(it).toString() }.toTypedArray()
        AlertDialog.Builder(this).setTitle("Aplicações de Leonida")
            .setItems(names) { _, which -> startActivity(pm.getLaunchIntentForPackage(apps[which].packageName)) }
            .setNegativeButton("Fechar", null).show()
    }
}
