package com.example.myimageapp

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.myimageapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSelf.setOnClickListener {
            startActivity(Intent(this, SelfActivity::class.java))
        }
        binding.btnFan.setOnClickListener {
            startActivity(Intent(this, FanActivity::class.java))
        }
    }
}
