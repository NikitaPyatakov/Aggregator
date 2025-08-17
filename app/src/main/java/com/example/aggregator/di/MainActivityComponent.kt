package com.example.aggregator.di

import androidx.fragment.app.FragmentManager
import com.example.aggregator.MainActivity
import com.example.navigation.di.ContainerId
import dagger.BindsInstance
import dagger.Component

@Component(modules = [MainActivityModule::class])
interface MainActivityComponent {
    fun inject(activity: MainActivity)

    @Component.Factory
    interface Factory {
        fun create(
            @BindsInstance fragmentManager: FragmentManager,
            @BindsInstance @ContainerId containerId: Int
        ): MainActivityComponent
    }
}