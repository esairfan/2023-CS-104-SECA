package com.example.evaluation

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ConfirmationActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_confirmation)

        val name = intent.getStringExtra("FULL_NAME")
        val phone = intent.getStringExtra("PHONE")
        val email = intent.getStringExtra("EMAIL")
        val type = intent.getStringExtra("EVENT_TYPE")
        val date = intent.getStringExtra("EVENT_DATE")
        val gender = intent.getStringExtra("GENDER")
        val imageUriString = intent.getStringExtra("IMAGE_URI")

        findViewById<TextView>(R.id.tvDispName).text = "Full Name: $name"
        findViewById<TextView>(R.id.tvDispPhone).text = "Phone: $phone"
        findViewById<TextView>(R.id.tvDispEmail).text = "Email: $email"
        findViewById<TextView>(R.id.tvDispType).text = "Event Type: $type"
        findViewById<TextView>(R.id.tvDispDate).text = "Date: $date"
        findViewById<TextView>(R.id.tvDispGender).text = "Gender: $gender"

        imageUriString?.let {
            findViewById<ImageView>(R.id.ivDispImage).setImageURI(Uri.parse(it))
        }

        findViewById<Button>(R.id.btnBackHome).setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
    }
}