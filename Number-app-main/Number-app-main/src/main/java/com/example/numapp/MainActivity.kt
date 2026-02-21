package com.example.numapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.numapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val numbers = listOf(
            Number(R.drawable.number_one, "One", "واحد"),
            Number(R.drawable.number_two, "Two", "اثنان"),
            Number(R.drawable.number_three, "Three", "ثلاثة"),
            Number(R.drawable.number_four, "Four", "أربعة"),
            Number(R.drawable.number_five, "Five", "خمسة"),
            Number(R.drawable.number_six ,"Six", "ستة"),
            Number(R.drawable.number_seven, "Seven", "سبعة"),
            Number(R.drawable.number_eight, "Eight", "ثمانية"),
            Number(R.drawable.number_nine, "Nine", "تسعة"),
            Number(R.drawable.number_ten, "Ten", "عشرة")
        )

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = NumberAdapter(numbers)
    }
}