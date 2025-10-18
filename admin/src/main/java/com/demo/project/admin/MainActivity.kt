package com.demo.project.admin

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val upload = findViewById<Button>(R.id.upload)
        val update = findViewById<Button>(R.id.update)
        val delete = findViewById<Button>(R.id.delete)

        upload.setOnClickListener {

            val intent = Intent(this,Upload_Activity::class.java)
            startActivity(intent)
        }

        update.setOnClickListener {

            val intent = Intent(this,Update_Activity::class.java)
            startActivity(intent)
        }

        delete.setOnClickListener {

            val intent = Intent(this,DeleteActivity::class.java)
            startActivity(intent)
        }

    }
}