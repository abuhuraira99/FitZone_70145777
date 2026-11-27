package com.example.fitzone;

import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.bottomnavigation.BottomNavigationView;

/**
 * Task 5 and Task 7: the main screen.
 * A bottom navigation bar switches between three fragments,
 * and every lifecycle callback is written to Logcat.
 */
public class MainActivity extends AppCompatActivity {

    private static final String TAG = "FitZone";

    // Holds the member's name, SAP ID and email for the fragments
    private Bundle memberBundle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Log.d(TAG, "onCreate: main screen created");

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

    // Task 7: lifecycle logging. Filter Logcat by the tag "FitZone" to see these.

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "onStart: main screen is visible");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume: main screen resumed, member can use it");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "onPause: main screen paused");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "onStop: main screen is no longer visible");
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d(TAG, "onRestart: main screen opened again");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy: main screen destroyed");
    }
}
