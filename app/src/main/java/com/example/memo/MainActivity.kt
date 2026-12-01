package com.example.memo

import android.annotation.SuppressLint
import android.app.Activity
import android.content.res.Configuration
import android.graphics.Color
import android.os.Bundle
import android.webkit.JavascriptInterface
import android.webkit.WebView

class MainActivity : Activity() {
    private lateinit var web: WebView

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(b: Bundle?) {
        super.onCreate(b)
        val dark = (resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES
        window.statusBarColor = if (dark) Color.BLACK else Color.parseColor("#F2F2F7")
        window.navigationBarColor = window.statusBarColor
        if (android.os.Build.VERSION.SDK_INT >= 23 && !dark)
            window.decorView.systemUiVisibility = 0x2000 or 0x10
        web = WebView(this)
        web.settings.javaScriptEnabled = true
        web.settings.domStorageEnabled = true
        web.addJavascriptInterface(object { @JavascriptInterface fun exit() { runOnUiThread { finish() } } }, "App")
        web.setBackgroundColor(if (dark) Color.BLACK else Color.parseColor("#F2F2F7"))
        setContentView(web)
        web.loadUrl("file:///android_asset/index.html")
    }

    @Deprecated("")
    override fun onBackPressed() { web.evaluateJavascript("back()", null) }
}
