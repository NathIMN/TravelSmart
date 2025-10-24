package com.example.travelsmart

import com.google.android.material.bottomnavigation.BottomNavigationView
import androidx.core.view.size
import androidx.core.view.get

fun clearBottomNavSelection(bottomNav: BottomNavigationView) {
    bottomNav.menu.setGroupCheckable(0, true, false)
    for (i in 0 until bottomNav.menu.size) {
        bottomNav.menu[i].isChecked = false
    }
    bottomNav.menu.setGroupCheckable(0, true, true)
}