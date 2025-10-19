package com.example.loginapp

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class WelcomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome)

        val welcomeText: TextView = findViewById(R.id.welcomeText)
        val accountName = intent.getStringExtra("accountName") ?: "User"
        welcomeText.text = "Welcome $accountName!"
    }
}