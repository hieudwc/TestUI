package com.example.test_ui

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.test_ui.databinding.ActivityMainBinding
import com.google.android.material.tabs.TabLayoutMediator

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        enableEdgeToEdge()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        initAdapter()
    }
    private fun initAdapter(){
        val adapter = ViewPagerAdapter(this)
        binding.vp2.adapter = adapter
        val viewPager2 = binding.vp2
        val tabLayout = binding.tabLayout
        TabLayoutMediator(tabLayout, viewPager2) {tab, position ->
            tab.text = when(position){
                0 -> "Image"
                1 -> "File"
                2 -> "Link"
                else -> "Image/Video"
            }
        }.attach()
    }
}