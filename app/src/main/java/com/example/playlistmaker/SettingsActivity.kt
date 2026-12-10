package com.example.playlistmaker

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.net.toUri

class SettingsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_settings)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val backArrow = findViewById<Button>(R.id.back_arrow_button)

        backArrow.setOnClickListener {
            finish()
        }

        val shareButton = findViewById<LinearLayout>(R.id.share_app_button)

        shareButton.setOnClickListener {
            val intent = Intent(Intent.ACTION_SEND)
            intent.type = "text/plain"
            intent.putExtra(Intent.EXTRA_TEXT, getString(R.string.url_android))
            startActivity(Intent.createChooser(intent, getString(R.string.share_app)))
        }

        val supportButton = findViewById<LinearLayout>(R.id.support_button)

        supportButton.setOnClickListener {
            val intent = Intent(Intent.ACTION_SENDTO)
            intent.data = "mailto:".toUri()
            intent.putExtra(Intent.EXTRA_EMAIL, arrayOf(getString(R.string.my_email)))
            intent.putExtra(Intent.EXTRA_SUBJECT, getString(R.string.mail_title))
            intent.putExtra(Intent.EXTRA_TEXT, getString(R.string.mail_message))
            startActivity(intent)
        }

        val thermsButton = findViewById<LinearLayout>(R.id.therms_button)

        thermsButton.setOnClickListener {

            val intent = Intent(Intent.ACTION_VIEW, getString(R.string.url_offer).toUri())

            startActivity(intent)
        }
    }
}
