package com.example.aboutmeapp

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class ContactActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_contact)

        val linkedin = findViewById<Button>(R.id.btnLinkedin)
        val whatsapp = findViewById<Button>(R.id.btnWhatsapp)
        val email = findViewById<Button>(R.id.btnEmail)

        // LinkedIn
        linkedin.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW,
                Uri.parse("https://www.linkedin.com"))
            startActivity(intent)
        }

        // WhatsApp
        whatsapp.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW,
                Uri.parse("https://wa.me/569XXXXXXXX"))
            startActivity(intent)
        }

        // Email
        email.setOnClickListener {
            val intent = Intent(Intent.ACTION_SENDTO)
            intent.data = Uri.parse("mailto:tuemail@gmail.com")
            intent.putExtra(Intent.EXTRA_SUBJECT, "Contacto")
            intent.putExtra(Intent.EXTRA_TEXT, "Hola!")
            startActivity(intent)
        }
    }
}