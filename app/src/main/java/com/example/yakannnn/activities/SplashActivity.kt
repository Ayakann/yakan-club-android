package com.example.yakannnn.activities

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.view.animation.AnimationUtils
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.yakannnn.R

class SplashActivity : AppCompatActivity() {

    private val splashDelay = 4000L // 4 seconds

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        // Initialize UI elements
        val logo: ImageView = findViewById(R.id.logo)
        val appTitle: TextView = findViewById(R.id.app_title)

        // Load animations
        val fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in)
        val zoomIn = AnimationUtils.loadAnimation(this, R.anim.zoom_in)

        // Start animations
        logo.startAnimation(fadeIn)
        appTitle.visibility = View.VISIBLE
        appTitle.startAnimation(zoomIn)

        // Navigate to the LoginActivity after a delay
        Handler(Looper.getMainLooper()).postDelayed({
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish()
        }, splashDelay)
    }
}
