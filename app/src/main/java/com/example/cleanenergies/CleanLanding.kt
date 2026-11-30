package com.example.cleanenergies

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity

class CleanLanding : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_clean_landing)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val btnVolverTop = findViewById<View>(R.id.btnVolverTop)
        btnVolverTop.setOnClickListener {
            finish()
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}