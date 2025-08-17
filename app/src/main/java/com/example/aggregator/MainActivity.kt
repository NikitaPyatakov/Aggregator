package com.example.aggregator

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.aggregator.databinding.ActivityMainBinding
import com.example.aggregator.di.DaggerMainActivityComponent
import com.example.navigation.Navigation
import javax.inject.Inject

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    @Inject
    lateinit var navigation: Navigation

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val navigationComponent = DaggerMainActivityComponent.factory()
            .create(
                fragmentManager = supportFragmentManager,
                containerId = R.id.fragment_container
            )
        navigationComponent.inject(this)
        navigation.openLoginScreen("Initial param")
    }
}