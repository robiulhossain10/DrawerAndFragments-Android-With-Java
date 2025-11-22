
package com.robiul.drawerandfragments;

import android.os.Bundle;
import android.view.MenuItem;

import androidx.activity.EdgeToEdge;
import androidx.activity.OnBackPressedCallback;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;

import com.google.android.material.navigation.NavigationView;
import com.robiul.drawerandfragments.fragment.About;
import com.robiul.drawerandfragments.fragment.Contacts;
import com.robiul.drawerandfragments.fragment.Home;
import com.robiul.drawerandfragments.fragment.NewsFragment;

public class MainActivity extends AppCompatActivity {

    private DrawerLayout drawerLayout;
    private NavigationView navigationView;
    private Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this); // Optional, makes status bar transparent
        setContentView(R.layout.activity_main);

        // Initialize views
        drawerLayout = findViewById(R.id.drawerLayout);
        navigationView = findViewById(R.id.nav_view);
        toolbar = findViewById(R.id.toolbar);

        // Set toolbar
        setSupportActionBar(toolbar);
//        getSupportActionBar().setTitle("My App");

        // Drawer toggle (hamburger icon)
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawerLayout, toolbar,
                R.string.navigation_drawer_open,
                R.string.navigation_drawer_close
        );
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();

        // Handle drawer menu clicks
        navigationView.setNavigationItemSelectedListener(item -> {
            handleMenuClick(item);
            drawerLayout.closeDrawer(GravityCompat.START);
            return true;
        });

        // Load default fragment on app start
        if (savedInstanceState == null) {
            loadFragment(new Home());
            setToolbarTitle("Home");
            navigationView.setCheckedItem(R.id.nav_view);
        }

        // Handle back gestures and button
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                    drawerLayout.closeDrawer(GravityCompat.START);
                } else {
                    setEnabled(false);
                    getOnBackPressedDispatcher().onBackPressed();
                }
            }
        });
    }

    private void handleMenuClick(@NonNull MenuItem item) {
        Fragment selectedFragment = null;
        int id = item.getItemId();

        if (id == R.id.homeItemId) {
            selectedFragment = new Home(); // Default fragment
            setToolbarTitle("Home");
        } else if (id == R.id.aboutItemId) {
            selectedFragment = new About();
            setToolbarTitle("About");
        } else if (id == R.id.newsItemId) {
            selectedFragment = new NewsFragment();
            setToolbarTitle("News");
        } else if (id == R.id.contactsItemId) {
            selectedFragment = new Contacts();
            setToolbarTitle("Contacts");
        } else if (id == R.id.logoutItemId) {
            finish(); // Close app on logout
            return;
        }

        if (selectedFragment != null) {
            loadFragment(selectedFragment);

        }
    }

    /**
     * Load fragment into the fragment container
     */
    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .commit();
    }

    public void setToolbarTitle(String title){
        if (getSupportActionBar() != null){
            getSupportActionBar().setTitle(title);
        }
    }
}