package com.example.navigation

import androidx.fragment.app.FragmentManager
import com.example.auth.AuthFragment
import com.example.navigation.di.ContainerId
import javax.inject.Inject

class NavigationImpl @Inject constructor(
    private val fragmentManager: FragmentManager,
    @ContainerId private val containerId: Int
): Navigation {

    override fun openLoginScreen(param: String) {
        val fragment = AuthFragment.newInstance(param)
        fragmentManager.beginTransaction()
            .replace(containerId, fragment)
            .commit()
    }
}