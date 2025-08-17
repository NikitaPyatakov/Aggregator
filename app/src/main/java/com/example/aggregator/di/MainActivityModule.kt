package com.example.aggregator.di

import androidx.fragment.app.FragmentManager
import androidx.navigation.Navigator
import com.example.navigation.Navigation
import com.example.navigation.NavigationImpl
import com.example.navigation.di.ContainerId
import dagger.Module
import dagger.Provides

@Module
object MainActivityModule {

    @Provides
    fun provideNavigation(impl: NavigationImpl): Navigation = impl

    @Provides
    fun provideNavigator(
        fragmentManager: FragmentManager,
        @ContainerId containerId: Int
    ): NavigationImpl = NavigationImpl(fragmentManager, containerId)
}