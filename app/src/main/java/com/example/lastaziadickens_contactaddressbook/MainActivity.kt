package com.example.lastaziadickens_contactaddressbook

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.content.Intent
import android.widget.Button

//Lastazia Dickens
//06-19-2026
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val contact1btn = findViewById<Button>(R.id.btnContact1)
        val contact2btn = findViewById<Button>(R.id.btnContact2)
        contact1btn.setOnClickListener {
            val intent = Intent(this, Contact1Activity::class.java)
            startActivity(intent)
        }

        contact2btn.setOnClickListener {
            val intent = Intent(this, Contact2Activity::class.java)
            startActivity(intent)
        }


    }
}