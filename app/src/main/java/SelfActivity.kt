package com.example.myimageapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.myimageapp.databinding.ActivitySelfBinding

class SelfActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySelfBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySelfBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.imgSelf.setImageResource(R.drawable.me_profile)
    }
}
