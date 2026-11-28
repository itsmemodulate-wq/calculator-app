package com.mae.calculator

import android.annotation.SuppressLint
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val webView = WebView(this)
        setContentView(webView)

        webView.settings.javaScriptEnabled = true
        webView.settings.domStorageEnabled = true

        // Typing 2026 and pressing = navigates to open.spotify.com.
        // Intercept that and open it as a real Android intent so the
        // Spotify app launches when installed.
        webView.webViewClient = object : WebViewClient() {
            override fun shouldOverrideUrlLoading(
                view: WebView?,
                request: WebResourceRequest?
            ): Boolean {
                val url = request?.url?.toString() ?: return false
                if (url.contains("open.spotify.com") || url.startsWith("spotify:")) {
                    try {
                        startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("spotify://")))
                    } catch (e: Exception) {
                        startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://open.spotify.com/")))
                    }
                    return true
                }
                return false
            }
        }

        webView.loadUrl("file:///android_asset/www/index.html")
    }

    override fun onBackPressed() {
        val webView = findViewById<WebView>(android.R.id.content)
        @Suppress("DEPRECATION")
        super.onBackPressed()
    }
}
