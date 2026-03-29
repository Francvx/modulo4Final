package com.example.aboutmeapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val img = findViewById<ImageView>(R.id.imgProfile)
        val btn = findViewById<Button>(R.id.btnContact)

        // Glide (OBLIGATORIO)
        Glide.with(this)
            .load("https://i.pravatar.cc/300")
            .into(img)

        // Intent explícito
        btn.setOnClickListener {
            val intent = Intent(this, ContactActivity::class.java)
            startActivity(intent)
        }
    }
}