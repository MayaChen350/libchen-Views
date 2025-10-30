package io.github.mayachen350.libchenviews.activity.navdrawer

import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.drawerlayout.widget.DrawerLayout
import com.google.android.material.navigation.NavigationView

/**
 * `DrawerActivity` implements this. It defines fields it must implements.
 */
interface HasDrawer {
    var drawerLayout: DrawerLayout

    var navigationView: NavigationView

    /**
     * Exemple:
     * ```
     *  ActionBarDrawerToggle(this, drawerLayout, R.string.open_drawer, R.string.closed_drawer)
     *  ```
     */
    var actionBarDrawerToggle: ActionBarDrawerToggle

}