package com.example.meenabazar

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity

/** Lightweight launcher that keeps startup concerns outside the shopping shell. */
class SplashActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }
}
