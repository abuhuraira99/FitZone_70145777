package com.example.fitzone;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.bottomnavigation.BottomNavigationView;

/**
 * Task 5: the main screen.
 * A bottom navigation bar switches between three fragments.
 */
public class MainActivity extends AppCompatActivity {

    // Holds the member's name, SAP ID and email for the fragments
    private Bundle memberBundle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Data sent by SignInActivity
        String name = getIntent().getStringExtra("name");
        String sapId = getIntent().getStringExtra("sapId");
        String email = getIntent().getStringExtra("email");

        // Put it in a Bundle so every fragment can read it with getArguments()
        memberBundle = new Bundle();
        memberBundle.putString("name", name);
        memberBundle.putString("sapId", sapId);
        memberBundle.putString("email", email);

        BottomNavigationView bottomNav = findViewById(R.id.bottomNav);

        // Badge with the number 4 on the Facilities tab
        BadgeDrawable badge = bottomNav.getOrCreateBadge(R.id.nav_facilities);
        badge.setNumber(4);
        badge.setVisible(true);

        // Open the fragment that belongs to the tapped tab
        bottomNav.setOnItemSelectedListener(item -> {
            Fragment fragment;
            if (item.getItemId() == R.id.nav_home) {
                fragment = new HomeFragment();
            } else if (item.getItemId() == R.id.nav_facilities) {
                fragment = new FacilitiesFragment();
            } else {
                fragment = new ProfileFragment();
            }
            fragment.setArguments(memberBundle);
            loadFragment(fragment);
            return true;
        });

        // Show Home when the screen first opens
        // (after a screen rotation Android restores the open fragment by itself)
        if (savedInstanceState == null) {
            HomeFragment homeFragment = new HomeFragment();
            homeFragment.setArguments(memberBundle);
            loadFragment(homeFragment);
        }
    }

    // Replaces whatever is inside the FrameLayout container with the given fragment
    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .commit();
    }
}
