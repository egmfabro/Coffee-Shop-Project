package com.example.coffeeshopapplication

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.widget.TextView
import android.view.View
class CategoryFragment : Fragment(R.layout.category_fragment) {
    companion object {
        fun newInstance(menuItems: String): CategoryFragment {
            val fragment = CategoryFragment()
            val args = Bundle()
            args.putString("MENU_DATA", menuItems)
            fragment.arguments = args
            return fragment
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val menuText = arguments?.getString("MENU_DATA")
        view.findViewById<TextView>(R.id.categoryContent).text = menuText
    }
}