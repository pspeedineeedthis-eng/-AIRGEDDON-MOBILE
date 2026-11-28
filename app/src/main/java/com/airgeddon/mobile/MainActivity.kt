package com.airgeddon.mobile

import android.app.Activity
import android.os.Bundle
import android.content.Context
import android.graphics.Color
import android.graphics.Typeface
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.net.wifi.WifiInfo
import android.view.Gravity
import android.view.ViewGroup
import android.widget.*

class MainActivity : Activity() {
    private val bg = Color.rgb(9,9,11)
    private val panel = Color.rgb(24,19,23)
    private val red = Color.rgb(229,45,69)
    private lateinit var root: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg
        buildUi()
    }

    private fun text(value: String, size: Float, color: Int, bold: Boolean = false): TextView =
        TextView(this).apply {
            text = value; textSize = size; setTextColor(color)
            if (bold) setTypeface(Typeface.DEFAULT, Typeface.BOLD)
            setPadding(0, 7, 0, 7)
        }

    private fun buildUi() {
        root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 24, 22, 24)
            setBackgroundColor(bg)
        }
        val scroll = ScrollView(this).apply { addView(root) }
        setContentView(scroll)
        root.addView(text("AIRGEDDON  /  MOBILE", 13f, red, true))
        root.addView(text("Wireless diagnostics", 30f, Color.WHITE, true))
        root.addView(text("ANDROID 16  •  SAFE LOCAL CHECKS", 10f, Color.LTGRAY))
        card("DEVICE CONNECTION", connectionSummary())
        card("WI-FI DETAILS", wifiSummary())
        val refresh = Button(this).apply {
            text = "REFRESH DIAGNOSTICS"
            setTextColor(Color.WHITE); setBackgroundColor(red)
            setOnClickListener { buildUi() }
        }
        root.addView(refresh, LinearLayout.LayoutParams(-1, ViewGroup.LayoutParams.WRAP_CONTENT).apply { topMargin = 18 })
        card("NEARBY NETWORK SCANNING", "Android controls nearby Wi-Fi scans through system permissions and APIs. This safe build does not scan or enumerate surrounding networks. Open Settings → Network & internet → Internet to inspect nearby access points.")
        card("PRIVACY", "No account, telemetry, password collection, packet injection, deauthentication, handshake capture, or password cracking. Connection details are read locally from Android.")
        root.addView(text("AIRGEDDON MOBILE  •  VERSION 1.0.0", 10f, Color.GRAY).apply { gravity = Gravity.CENTER; setPadding(0,24,0,8) })
    }

    private fun card(title: String, body: String) {
        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(16, 12, 16, 12)
            setBackgroundColor(panel)
        }
        box.addView(text(title, 11f, red, true))
        box.addView(text(body, 14f, Color.WHITE))
        root.addView(box, LinearLayout.LayoutParams(-1, ViewGroup.LayoutParams.WRAP_CONTENT).apply { topMargin = 14 })
    }

    private fun connectionSummary(): String {
        val cm = getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val network = cm.activeNetwork ?: return "Status: Offline"
        val caps = cm.getNetworkCapabilities(network) ?: return "Status: Unknown"
        val type = when {
            caps.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) -> "Wi-Fi"
            caps.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) -> "Mobile data"
            caps.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET) -> "Ethernet"
            else -> "Other connection"
        }
        return "Status: Connected\nTransport: $type\nInternet validated: ${caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED)}"
    }

    private fun wifiSummary(): String {
        val cm = getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val caps = cm.getNetworkCapabilities(cm.activeNetwork) ?: return "No active Wi-Fi connection."
        if (!caps.hasTransport(NetworkCapabilities.TRANSPORT_WIFI)) return "Device is not currently connected over Wi-Fi."
        val info = caps.transportInfo as? WifiInfo
        return if (info == null) "Connected to Wi-Fi. Android does not expose further connection details to this app."
        else "SSID: ${info.ssid}\nSignal: ${info.rssi} dBm\nFrequency: ${info.frequency} MHz"
    }
}
