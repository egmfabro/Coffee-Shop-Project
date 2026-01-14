package com.example.coffeeshopapplication

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter

class CoffeePagerAdapter(fragmentActivity: FragmentActivity) : FragmentStateAdapter(fragmentActivity) {

    // Number of tabs
    override fun getItemCount(): Int = 3

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> CategoryFragment.newInstance("Espresso, Latte, Americano")
            1 -> CategoryFragment.newInstance("Iced Tea, Frappe, Cold Brew")
            else -> CategoryFragment.newInstance("Croissant, Muffin, Cookie")
        }
    }
}