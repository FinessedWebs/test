package com.example.paymyfines22

import android.os.Bundle
import android.view.View
import android.view.animation.AnimationUtils
import androidx.annotation.OptIn
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.forEach
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.badge.BadgeDrawable
import com.google.android.material.badge.BadgeUtils
import com.google.android.material.badge.ExperimentalBadgeUtils
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    private lateinit var topAppBar: MaterialToolbar
    private lateinit var bottomNav: BottomNavigationView
    private var cartBadge: BadgeDrawable? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        topAppBar = findViewById(R.id.topAppBar)
        setSupportActionBar(topAppBar)

        // ✅ Inflate cart icon
        topAppBar.inflateMenu(R.menu.menu_cart)

        val navController = findNavController(R.id.nav_host_fragment_activity_main)
        bottomNav = findViewById(R.id.bottom_nav)
        bottomNav.setupWithNavController(navController)

        val appBarConfiguration = AppBarConfiguration(
            setOf(R.id.homeFragment, R.id.vehicleFragment, R.id.notificationsFragment)
        )
        setupActionBarWithNavController(navController, appBarConfiguration)

        navController.addOnDestinationChangedListener { _, destination, _ ->
            when (destination.id) {
                R.id.loginFragment -> {
                    topAppBar.visibility = View.GONE
                    bottomNav.visibility = View.GONE
                }
                R.id.settingsFragment, R.id.detailsFragment, R.id.paymentFragment -> {
                    topAppBar.visibility = View.VISIBLE
                    bottomNav.visibility = View.GONE
                    updateCartBadge()
                }
                R.id.cartFragment -> {
                    topAppBar.visibility = View.VISIBLE
                    bottomNav.visibility = View.GONE
                    removeCartBadge()
                }
                R.id.signupFragment -> {
                    topAppBar.visibility = View.VISIBLE
                    bottomNav.visibility = View.GONE
                }
                else -> {
                    topAppBar.visibility = View.VISIBLE
                    bottomNav.visibility = View.VISIBLE
                    updateCartBadge()
                }
            }
        }

        // ✅ Navigate to cart when clicked
        topAppBar.setOnMenuItemClickListener { menuItem ->
            if (menuItem.itemId == R.id.action_cart) {
                navController.navigate(R.id.cartFragment)
                true
            } else false
        }
    }

    override fun onResume() {
        super.onResume()
        updateCartBadge()
    }

    @OptIn(ExperimentalBadgeUtils::class)
    fun updateCartBadge() {
        val topAppBar = findViewById<MaterialToolbar>(R.id.topAppBar)
        val badge = BadgeDrawable.create(this)
        val count = CartManager.getCart(this).size

        if (count > 0) {
            badge.number = count
            badge.isVisible = true
            BadgeUtils.attachBadgeDrawable(badge, topAppBar, R.id.action_cart)
        } else {
            BadgeUtils.detachBadgeDrawable(badge, topAppBar, R.id.action_cart)
        }
    }

    private fun removeCartBadge() {
        cartBadge?.isVisible = false
    }

    // ✅ Bounce Animation Trigger (Call this after adding to cart)
    fun animateCartIcon() {
        val topAppBar = findViewById<MaterialToolbar>(R.id.topAppBar)
        val menuItem = topAppBar.findViewById<View>(R.id.action_cart)
        menuItem?.animate()?.scaleX(1.3f)?.scaleY(1.3f)?.setDuration(120)?.withEndAction {
            menuItem.animate().scaleX(1f).scaleY(1f).duration = 120
        }
    }

    override fun onSupportNavigateUp(): Boolean {
        val navController = findNavController(R.id.nav_host_fragment_activity_main)
        return navController.navigateUp() || super.onSupportNavigateUp()
    }
}
