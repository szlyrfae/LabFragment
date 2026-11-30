package com.athirah.myapplication

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.athirah.myapplication.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Initial screen
        if (savedInstanceState == null) {
            showFragment(HomeFragment())
        }

        binding.btnHome.setOnClickListener {
            showFragment(HomeFragment())
        }

        binding.btnProfile.setOnClickListener {
            showFragment(ProfileFragment.newInstance("Athirah", 21))
        }
    }

    private fun showFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }
}