package com.example.myimageapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.myimageapp.databinding.ActivityFanBinding
import com.squareup.picasso.Picasso

class FanActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFanBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFanBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val url = "https://encrypted-tbn2.gstatic.com/images?q=tbn:ANd9GcTEU197U_EgFrRuOPuOX4qG9gmuXrEtE0_wjGQ6l9ksAXlSNP-vqU03FomQuVuC_pHE4SnhZRYfBKpJ-oCqNmDpjumt_7w45g356YTB0Vfn"

        Picasso.get()
            .load(url)
            .placeholder(android.R.drawable.progress_indeterminate_horizontal)
            .error(android.R.drawable.ic_delete)
            .fit()
            .centerCrop()
            .into(binding.imgFan)
    }
}
