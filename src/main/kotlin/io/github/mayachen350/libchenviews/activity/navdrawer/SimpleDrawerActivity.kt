package io.github.mayachen350.libchenviews.activity.navdrawer

import android.content.Intent
import android.content.res.Configuration
import android.os.Bundle
import android.view.MenuItem
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.ActionBarDrawerToggle
import androidx.drawerlayout.widget.DrawerLayout
import androidx.viewbinding.ViewBinding
import io.github.mayachen350.libchenviews.http.SimpleCallback
import com.google.android.material.navigation.NavigationView
import io.github.mayachen350.libchenviews.R
import io.github.mayachen350.libchenviews.activity.BaseActivity
import retrofit2.Call
import retrofit2.Response

abstract class SimpleDrawerActivity<BINDING : ViewBinding> : BaseActivity<BINDING>(), HasDrawer {

    abstract override var drawerLayout: DrawerLayout
    abstract override var navigationView: NavigationView
    abstract override var actionBarDrawerToggle: ActionBarDrawerToggle

    protected open fun setupDrawer() {
        setupDrawerName()
        setupDrawerApplicationBar()
        setupDrawerItemSelected()
    }

    private fun setupDrawerName() {
        drawerLayout.addDrawerListener(object : DrawerLayout.DrawerListener {
            override fun onDrawerSlide(drawerView: View, slideOffset: Float) {
                findViewById<TextView>(R.id.drawer_title_tv).text =
                    PersistentSessionData.connectedUserUsername
            }

            override fun onDrawerOpened(drawerView: View) {}

            override fun onDrawerClosed(drawerView: View) {}

            override fun onDrawerStateChanged(newState: Int) {}

        })
    }

    private fun setupDrawerApplicationBar() {
        supportActionBar!!.setDisplayHomeAsUpEnabled(true)
        drawerLayout.addDrawerListener(actionBarDrawerToggle)
        actionBarDrawerToggle.syncState()
    }

    /**
     * Here you should define what button of the drawer does what.
     */
    abstract fun bindItemSelected(item: MenuItem)


    private fun setupDrawerItemSelected() {
        navigationView.setNavigationItemSelectedListener { item ->
            when (item.itemId) {
                R.id.accueil_item -> {
                    startActivity(
                        Intent(this, AccueilActivity::class.java)
                    )
                }

                R.id.ajouter_item -> {
                    startActivity(
                        Intent(this, CreationActivity::class.java)
                    )
                }

                R.id.deconnexion_item -> {
                    httpRequestWithLoading(findViewById(R.id.main)) { dismissSnackBar ->
                        RetrofitUtil.get().signOut().enqueue(
                            object : SimpleCallback<String>() {
                                override fun onSuccessfulResponse(
                                    call: Call<String>,
                                    response: Response<String>
                                ) {
                                    super.onSuccessfulResponse(call, response)
                                    dismissSnackBar()
                                }

                                override fun onFailure(call: Call<String>, t: Throwable) {
                                    super.onFailure(call, t)
                                    dismissSnackBar()
                                }
                            }
                        )
                    }
                    startActivity(
                        Intent(this, ConnexionActivity::class.java)
                    )
                }
            }
            false
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (actionBarDrawerToggle.onOptionsItemSelected(item)) {
            return true;
        }
        return super.onOptionsItemSelected(item)
    }

    override fun onPostCreate(savedInstanceState: Bundle?) {
        super.onPostCreate(savedInstanceState)
        actionBarDrawerToggle.syncState()
    }

    override fun onConfigurationChanged(newConfig: Configuration) {
        actionBarDrawerToggle.onConfigurationChanged(newConfig)
        super.onConfigurationChanged(newConfig)
    }
}