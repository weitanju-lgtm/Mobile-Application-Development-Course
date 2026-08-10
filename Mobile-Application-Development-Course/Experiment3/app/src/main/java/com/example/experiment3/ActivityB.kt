package com.example.experiment3

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ActivityB : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_b)

        val receivedMessage = intent.getStringExtra("MESSAGE")

        val textView: TextView = findViewById(R.id.textView)
        textView.text = "收到的消息: $receivedMessage"

        Toast.makeText(this, "收到消息: $receivedMessage", Toast.LENGTH_LONG).show()

        val btnBack: Button = findViewById(R.id.btnBack)
        btnBack.setOnClickListener {
            finish()
        }
    }
}